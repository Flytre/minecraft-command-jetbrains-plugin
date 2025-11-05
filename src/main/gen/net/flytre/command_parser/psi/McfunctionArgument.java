// This is a generated file. Not intended for manual editing.
package net.flytre.command_parser.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface McfunctionArgument extends PsiElement {

  @Nullable
  McfunctionEntitySelector getEntitySelector();

  @Nullable
  McfunctionGenericArgument getGenericArgument();

  @Nullable
  McfunctionLocation getLocation();

  @Nullable
  McfunctionNbtCompound getNbtCompound();

  @Nullable
  McfunctionParameterizedIdentifier getParameterizedIdentifier();

}
