package io.github.kyay10.prettifykotlin

import com.intellij.lang.ASTNode
import com.intellij.lang.folding.FoldingBuilderEx
import com.intellij.openapi.editor.Document
import com.intellij.openapi.project.DumbAware
import com.intellij.psi.PsiElement
import com.intellij.psi.util.childLeafs
import com.intellij.psi.util.elementType
import io.github.kyay10.prettifykotlin.Settings.Companion.settings
import org.jetbrains.kotlin.lexer.KtSingleValueToken
import org.jetbrains.kotlin.lexer.KtTokens
import java.util.regex.PatternSyntaxException

class TokenFoldingBuilder : FoldingBuilderEx(), DumbAware {
  override fun buildFoldRegions(root: PsiElement, document: Document, quick: Boolean) = with(document) {
    buildList {
      val (tokenToReplacement, identifierToReplacement) = root.project.settings
      root.childLeafs().forEach { element ->
        tokenToReplacement[(element.elementType as? KtSingleValueToken)?.code]?.let { replacement ->
          add(prettyFoldingDescriptor(element, replacement))
          return@forEach
        }
        if (element.elementType == KtTokens.IDENTIFIER) {
          val replacement =
            identifierToReplacement.fold(element.text) { acc, (regex, replacement) ->
              try {
                acc.replace(regex.toRegex(), replacement)
              } catch (_: PatternSyntaxException) {
                acc
              }
            }
          add(prettyFoldingDescriptor(element, replacement))
        }
      }
    }.filterNotNull().toTypedArray()
  }

  override fun getPlaceholderText(node: ASTNode) = null

  override fun isCollapsedByDefault(node: ASTNode): Boolean = true
}
