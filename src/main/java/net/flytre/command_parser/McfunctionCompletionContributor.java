package net.flytre.command_parser;

import com.intellij.codeInsight.completion.*;
import com.intellij.codeInsight.lookup.LookupElementBuilder;
import com.intellij.patterns.PlatformPatterns;
import com.intellij.psi.PsiElement;
import com.intellij.util.ProcessingContext;
import net.flytre.command_parser.psi.McfunctionTypes;
import org.jetbrains.annotations.NotNull;

public class McfunctionCompletionContributor extends CompletionContributor {
    public McfunctionCompletionContributor() {
        extend(CompletionType.BASIC, PlatformPatterns.psiElement(McfunctionTypes.COMMAND), new CommandCompleter());
    }

    static class CommandCompleter extends CompletionProvider<CompletionParameters> {

        @Override
        protected void addCompletions(@NotNull CompletionParameters parameters, @NotNull ProcessingContext context, @NotNull CompletionResultSet result) {
            PsiElement element = parameters.getPosition();
            result.addElement(LookupElementBuilder.create("Hello"));
        }
    }
}
