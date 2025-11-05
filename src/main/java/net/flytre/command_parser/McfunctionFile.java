package net.flytre.command_parser;

import com.intellij.extapi.psi.PsiFileBase;
import com.intellij.openapi.fileTypes.FileType;
import com.intellij.psi.FileViewProvider;
import org.jetbrains.annotations.NotNull;

public class McfunctionFile extends PsiFileBase {
    protected McfunctionFile(@NotNull FileViewProvider viewProvider) {
        super(viewProvider, McfunctionLanguage.INSTANCE);
    }

    @Override
    public @NotNull FileType getFileType() {
        return McfunctionFileType.INSTANCE;
    }

    @Override
    public String toString() {
        return "Mcfunction File";
    }
}
