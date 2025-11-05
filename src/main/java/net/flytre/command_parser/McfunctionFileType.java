package net.flytre.command_parser;

import com.intellij.openapi.fileTypes.LanguageFileType;
import com.intellij.openapi.util.NlsContexts;
import com.intellij.openapi.util.NlsSafe;
import org.jetbrains.annotations.NonNls;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;

public class McfunctionFileType extends LanguageFileType {

    public static final McfunctionFileType INSTANCE = new McfunctionFileType();


    private McfunctionFileType() {
        super(McfunctionLanguage.INSTANCE);
    }

    @Override
    public @NonNls @NotNull String getName() {
        return "Minecraft Function";
    }

    @Override
    public @NlsContexts.Label @NotNull String getDescription() {
        return "File type for Minecraft datapack functions.";
    }

    @Override
    public @NlsSafe @NotNull String getDefaultExtension() {
        return "mcfunction";
    }

    @Override
    public Icon getIcon() {
        return McfunctionIcons.MCFUNCTION_ICON;
    }
}
