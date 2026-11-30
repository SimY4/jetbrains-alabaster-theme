import io.pebbletemplates.pebble.PebbleEngine
import io.pebbletemplates.pebble.loader.FileLoader
import org.jetbrains.intellij.platform.gradle.TestFrameworkType
import org.xml.sax.ErrorHandler
import org.xml.sax.SAXParseException
import javax.xml.XMLConstants
import javax.xml.transform.stream.StreamSource
import javax.xml.validation.SchemaFactory

buildscript {
  repositories {
    mavenCentral()
  }

  dependencies {
    classpath(libs.pebble)
  }
}

plugins {
  id("org.jetbrains.kotlin.jvm")
  id("org.jetbrains.intellij.platform")
  id("org.jetbrains.changelog")
}

dependencies {
  intellijPlatform {
    intellijIdea("2025.2.6.2")
    bundledPlugins("com.intellij.java", "org.jetbrains.kotlin", "org.jetbrains.plugins.yaml")
    plugins(
      "com.cursiveclojure.cursive:2025.2-252",
      "com.jetbrains.rust:252.27397.133",
      "JavaScript:252.27397.106",
      "org.intellij.scala:2025.2.30",
      "org.jetbrains.plugins.go:252.26830.24",
      "PsiViewer:252.23892.248",
      "PythonCore:252.27397.103"
    )
    testFramework(TestFrameworkType.Platform)
  }
}

intellijPlatform {
  buildSearchableOptions = false

  pluginConfiguration {
    ideaVersion {
      sinceBuild = "231"
    }
  }
}

tasks.register("generate") {
  notCompatibleWithConfigurationCache("Pebble classes are not serializable")
  description = "Generates theme and scheme files from pebble templates"
  finalizedBy("validateSchemes")

  inputs.dir("src/main/templates")
  outputs.dir("src/main/resources/themes")

  doLast {
    val engine = PebbleEngine.Builder()
      .strictVariables(true)
      .loader(FileLoader(file("src/main/templates/").absolutePath).apply { suffix = ".pebble" })
      .build()
    val themeTemplate = engine.getTemplate("theme")
    val schemeTemplate = engine.getTemplate("alabaster")

    val themesDir = file("src/main/resources/themes")
    if (!themesDir.exists()) {
      themesDir.mkdirs()
    }

    listOf("bg", "dark", "mono", "mono-dark", "").forEach { variant ->
      val nameSuffix = when (variant) {
        "" -> ""
        "bg" -> " BG"
        else -> variant.split('-').joinToString(" ", prefix = " ") { word -> word.replaceFirstChar { it.titlecaseChar() } }
      }
      val fileSuffix = if (variant.isEmpty()) variant else "-$variant"
      val background = when (variant) {
        "" -> "F7F7F7"
        "bg", "mono" -> "FFFFFF"
        "mono-dark" -> "111111"
        "dark" -> "0E1415"
        else -> throw IllegalArgumentException("Unknown variant: $variant")
      }

      val context = mapOf("variant" to variant, "name_suffix" to nameSuffix, "file_suffix" to fileSuffix, "primary_background" to background)
      file("src/main/resources/themes/alabaster$fileSuffix.xml").writer().use { schemeTemplate.evaluate(it, context) }
      file("src/main/resources/themes/alabaster$fileSuffix.theme.json").writer().use { themeTemplate.evaluate(it, context) }
    }
  }
}

tasks.register("validateSchemes") {
  description = "Validates generated color schemes against src/main/schema/color-scheme.xsd"

  val schemaFile = file("src/main/schema/color-scheme.xsd")
  val schemes = fileTree("src/main/resources/themes") { include("*.xml") }
  val projectRoot = projectDir
  inputs.file(schemaFile)
  inputs.files(schemes)

  doLast {
    val schema = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI).newSchema(schemaFile)
    val errors = mutableListOf<String>()
    schemes.files.sorted().forEach { scheme ->
      schema.newValidator().apply {
        errorHandler = object : ErrorHandler {
          override fun warning(e: SAXParseException) = Unit
          override fun error(e: SAXParseException) {
            errors += "${scheme.relativeTo(projectRoot)}:${e.lineNumber}:${e.columnNumber}: ${e.message}"
          }
          override fun fatalError(e: SAXParseException) = throw e
        }
      }.validate(StreamSource(scheme))
    }

    if (errors.isNotEmpty()) {
      throw GradleException("Color schemes don't match ${schemaFile.relativeTo(projectRoot)}:\n" + errors.joinToString("\n"))
    }
  }
}

tasks {
  clean {
    delete("src/main/resources/themes")
  }

  processResources {
    dependsOn("generate")
  }

  wrapper {
    gradleVersion = "9.9.2"
  }
}
