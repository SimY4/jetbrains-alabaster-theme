package com.github.simy4.alabaster

import com.intellij.lang.annotation.AnnotationHolder
import com.intellij.lang.annotation.Annotator
import com.intellij.lang.annotation.HighlightSeverity
import com.intellij.psi.PsiElement
import com.intellij.psi.util.elementType
import org.jetbrains.kotlin.KtNodeTypes

class KotlinAnnotator : Annotator {
  override fun annotate(element: PsiElement, holder: AnnotationHolder) {
    val elementType = element.elementType
    // KtNodeTypes is the public alias: KtStubElementTypes is internal since 263 and its fields changed type,
    // which breaks binaries compiled against older IDEs with NoSuchFieldError.
    if (KtNodeTypes.BOOLEAN_CONSTANT == elementType
      || KtNodeTypes.NULL == elementType
    ) {
      holder.newSilentAnnotation(HighlightSeverity.TEXT_ATTRIBUTES)
        .textAttributes(AlabasterColors.CONSTANT)
        .create()
    }
  }
}