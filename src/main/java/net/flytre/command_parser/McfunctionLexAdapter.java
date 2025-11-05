package net.flytre.command_parser;

import com.intellij.lexer.FlexAdapter;
import com.intellij.lexer.FlexLexer;
import org.jetbrains.annotations.NotNull;

public class McfunctionLexAdapter extends FlexAdapter {
    public McfunctionLexAdapter() {
        super(new McfunctionLexer(null));
    }
}
