import io.pebbletemplates.pebble.PebbleEngine
import io.pebbletemplates.pebble.loader.FileLoader
import org.jetbrains.intellij.platform.gradle.IntelliJPlatformType
import org.jetbrains.intellij.platform.gradle.TestFrameworkType
import org.jetbrains.kotlin.gradle.dsl.KotlinVersion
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

// IntelliJ IDEA release to build and test against; override with -PplatformVersion=<version>.
val platformVersion = providers.gradleProperty("platformVersion").get()

// Since 263, the Rust plugin is published as separate builds for each OS and architecture.
val rustPluginClassifier = run {
  val os = System.getProperty("os.name").lowercase()
  val arch = if (System.getProperty("os.arch") in setOf("aarch64", "arm64")) "arm64" else "x86_64"
  when {
    "mac" in os -> "mac-$arch"
    "win" in os -> "windows-$arch"
    else -> "linux-$arch"
  }
}

class PlatformPlugins(val bundled: List<String>, val marketplace: List<String>)

val commonBundledPlugins = listOf("com.intellij.java", "org.jetbrains.kotlin", "org.jetbrains.plugins.yaml")

// Marketplace plugins are built for one IDE branch, and some plugins changed id or moved between bundled and
// Marketplace over time, so each supported platform version needs its own set.
// Keep entries oldest first: plugin verification relies on that order.
val platforms = mapOf(
  "2023.1.7" to PlatformPlugins(
    bundled = commonBundledPlugins + "JavaScript",
    marketplace = listOf(
      "com.cursiveclojure.cursive:1.13.3-2023.1",
      "org.rust.lang:0.4.200.5421-231",
      "org.intellij.scala:2023.1.25",
      "org.jetbrains.plugins.go:231.9392.1",
      "PsiViewer:231-SNAPSHOT",
      "Pythonid:231.9423.9",
    ),
  ),
  "2025.2.6.2" to PlatformPlugins(
    bundled = commonBundledPlugins,
    marketplace = listOf(
      "com.cursiveclojure.cursive:2025.2-252",
      "com.jetbrains.rust:252.27397.133",
      "JavaScript:252.27397.106",
      "org.intellij.scala:2025.2.30",
      "org.jetbrains.plugins.go:252.26830.24",
      "PsiViewer:252.23892.248",
      "PythonCore:252.27397.103",
    ),
  ),
  "2026.3.2" to PlatformPlugins(
    bundled = commonBundledPlugins,
    marketplace = listOf(
      "com.cursiveclojure.cursive:2026.4.1-263",
      "com.jetbrains.rust:263.9005.96-$rustPluginClassifier",
      "JavaScript:263.9005.84",
      "org.intellij.scala:2026.3.34",
      "org.jetbrains.plugins.go:263.9005.22",
      "PsiViewer:2026.3-EAP.6800.24",
      "PythonCore:263.9005.84",
    ),
  ),
)
val platform = platforms[platformVersion]
  ?: throw GradleException("No plugin versions for platformVersion=$platformVersion. Known versions: ${platforms.keys}")

dependencies {
  intellijPlatform {
    intellijIdea(platformVersion)
    bundledPlugins(platform.bundled)
    plugins(platform.marketplace)
    testFramework(TestFrameworkType.Platform)
  }
}

kotlin {
  compilerOptions {
    // The IDE supplies the Kotlin stdlib at runtime (kotlin.stdlib.default.dependency=false), so don't
    // call stdlib APIs newer than what older supported IDEs bundle, whatever compiler version builds this.
    apiVersion = KotlinVersion.KOTLIN_2_1
  }
}

intellijPlatform {
  buildSearchableOptions = false

  pluginConfiguration {
    ideaVersion {
      sinceBuild = "231"
    }
  }

  pluginVerification {
    ides {
      // A plugin built against one platform must also load on every newer one, so check this binary there too.
      // Plugin Verifier only supports IDEs from 2023.3 (233) on, so older platforms are compile-checked only.
      platforms.keys
        .dropWhile { it != platformVersion }
        .filter { version -> version.split('.').let { (year, release) -> "${year.takeLast(2)}$release".toInt() } >= 233 }
        .forEach { create(IntelliJPlatformType.IntellijIdea, it) }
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
        "dark" -> "0F1215"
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
