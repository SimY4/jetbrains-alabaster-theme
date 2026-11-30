package com.github.simy4.alabaster

import com.goide.GoTypes
import com.intellij.lang.annotation.AnnotationHolder
import com.intellij.lang.annotation.Annotator
import com.intellij.lang.annotation.HighlightSeverity
import com.intellij.psi.PsiElement
import com.intellij.psi.util.elementType

class GoAnnotator : Annotator {
  override fun annotate(element: PsiElement, holder: AnnotationHolder) {
    // Go has no literal keywords: true, false and nil are predeclared identifiers.
    if (GoTypes.IDENTIFIER == element.elementType
      && ("true" == element.text || "false" == element.text || "nil" == element.text)
    ) {
      holder.newSilentAnnotation(HighlightSeverity.TEXT_ATTRIBUTES)
        .textAttributes(AlabasterColors.CONSTANT)
        .create()
    }
  }
}
