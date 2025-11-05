// This is a generated file. Not intended for manual editing.
package net.flytre.command_parser.psi.impl;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.lang.ASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.util.PsiTreeUtil;
import static net.flytre.command_parser.psi.McfunctionTypes.*;
import com.intellij.extapi.psi.ASTWrapperPsiElement;
import net.flytre.command_parser.psi.*;

public class McfunctionParameterizedIdentifierImpl extends ASTWrapperPsiElement implements McfunctionParameterizedIdentifier {

  public McfunctionParameterizedIdentifierImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull McfunctionVisitor visitor) {
    visitor.visitParameterizedIdentifier(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof McfunctionVisitor) accept((McfunctionVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public McfunctionNamespace getNamespace() {
    return findChildByClass(McfunctionNamespace.class);
  }

  @Override
  @Nullable
  public McfunctionNbtCompound getNbtCompound() {
    return findChildByClass(McfunctionNbtCompound.class);
  }

  @Override
  @Nullable
  public McfunctionSquareArguments getSquareArguments() {
    return findChildByClass(McfunctionSquareArguments.class);
  }

}
