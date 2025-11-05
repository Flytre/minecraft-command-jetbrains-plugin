package net.flytre.command_parser;

import com.intellij.lang.Language;
import org.jetbrains.annotations.NonNls;
import org.jetbrains.annotations.NotNull;

public class McfunctionLanguage extends Language {

    public static final McfunctionLanguage INSTANCE = new McfunctionLanguage();

    protected McfunctionLanguage() {
        super("mcfunction");
    }
}
