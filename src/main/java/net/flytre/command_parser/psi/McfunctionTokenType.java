package net.flytre.command_parser.psi;

import com.intellij.lang.Language;
import com.intellij.psi.tree.IElementType;
import net.flytre.command_parser.McfunctionLanguage;
import org.jetbrains.annotations.NonNls;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class McfunctionTokenType extends IElementType {

    public McfunctionTokenType(@NonNls @NotNull String debugName) {
        super(debugName, McfunctionLanguage.INSTANCE);
    }

    @Override
    public String toString() {
        return "McfunctionTokenType." + super.toString();
    }
}
