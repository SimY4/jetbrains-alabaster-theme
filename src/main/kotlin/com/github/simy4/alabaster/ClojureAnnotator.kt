package com.github.simy4.alabaster

import com.intellij.lang.annotation.AnnotationHolder
import com.intellij.lang.annotation.Annotator
import com.intellij.lang.annotation.HighlightSeverity
import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.psi.PsiElement
import com.intellij.psi.util.elementType
import cursive.lexer.ClojureTokenTypes
import cursive.psi.ClojurePsiElement
import cursive.psi.api.ClListLike
import cursive.psi.api.ClojureFile
import cursive.psi.api.symbols.ClSymbol

class ClojureAnnotator : Annotator {
  override fun annotate(element: PsiElement, holder: AnnotationHolder) {
    when (element.elementType) {
      ClojureTokenTypes.SYMBOL_TOKEN -> {
        val symbol = element.parent
        if (isDefinedName(symbol)) {
          holder.highlight(AlabasterColors.DECLARATION)
        }

        // highlight namespaces with greyish colour
        if (symbol is ClSymbol && symbol.parent is ClSymbol) {
          holder.highlight(AlabasterColors.METADATA)
        }
      }

      // Top level parentheses are highlighted as standard parentheses, otherwise they are greyish colour.
      ClojureTokenTypes.LEFT_PAREN, ClojureTokenTypes.RIGHT_PAREN ->
        if (element.parent.parent is ClojureFile) {
          holder.highlight(AlabasterColors.TOP_LEVEL_PARENTHESES)
        }
    }
  }

  private fun isDefinedName(symbol: PsiElement?): Boolean {
    if (symbol !is ClSymbol) return false
    val form = symbol.parent
    val list = form as? ClListLike ?: return false
    if (list.type != ClojurePsiElement.LIST || list.headText !in DEFINITION_HEADS) return false
    return generateSequence(form.firstChild) { it.nextSibling }
      .filterIsInstance<ClSymbol>()
      .elementAtOrNull(1) == symbol
  }

  private fun AnnotationHolder.highlight(key: TextAttributesKey) {
    newSilentAnnotation(HighlightSeverity.TEXT_ATTRIBUTES).textAttributes(key).create()
  }

  private companion object {
    val DEFINITION_HEADS = setOf(
      "def",
      "defn",
      "defn-",
      "defmulti",
      "defmethod",
      "defmacro",
      "deftest",
      "definterface",
      "defprotocol",
      "deftype",
    )
  }
}
