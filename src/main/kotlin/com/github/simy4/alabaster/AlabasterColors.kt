package com.github.simy4.alabaster

import com.intellij.openapi.editor.colors.TextAttributesKey

/**
 * Attribute keys used by the Alabaster annotators.
 *
 * Only the Alabaster color schemes define these keys, and they deliberately have no fallback. In any other
 * scheme they resolve to no attributes, so the annotators leave that scheme's highlighting untouched.
 */
object AlabasterColors {
  /** Literal constants the language highlights as keywords, e.g. `true`, `false`, `null`. */
  val CONSTANT: TextAttributesKey = TextAttributesKey.createTextAttributesKey("ALABASTER_CONSTANT")

  /** The name being defined, e.g. `foo` in `(defn foo [])`. */
  val DECLARATION: TextAttributesKey = TextAttributesKey.createTextAttributesKey("ALABASTER_DECLARATION")

  /** Secondary information such as namespace qualifiers and YAML tags. */
  val METADATA: TextAttributesKey = TextAttributesKey.createTextAttributesKey("ALABASTER_METADATA")

  /** Parentheses of top-level Clojure forms, which stay in the text colour while nested ones are dimmed. */
  val TOP_LEVEL_PARENTHESES: TextAttributesKey =
    TextAttributesKey.createTextAttributesKey("ALABASTER_TOP_LEVEL_PARENTHESES")
}
