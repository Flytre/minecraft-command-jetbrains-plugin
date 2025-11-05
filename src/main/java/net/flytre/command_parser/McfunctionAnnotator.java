package net.flytre.command_parser;

import com.intellij.codeInspection.ProblemHighlightType;
import com.intellij.lang.ASTNode;
import com.intellij.lang.annotation.AnnotationHolder;
import com.intellij.lang.annotation.Annotator;
import com.intellij.lang.annotation.ExternalAnnotator;
import com.intellij.lang.annotation.HighlightSeverity;
import com.intellij.psi.PsiElement;
import net.flytre.command_parser.psi.McfunctionTypes;
import org.jetbrains.annotations.NotNull;

public class McfunctionAnnotator implements Annotator {
    @Override
    public void annotate(@NotNull PsiElement element, @NotNull AnnotationHolder holder) {
        if (!(element instanceof ASTNode astNode))
            return;

        if (astNode.getElementType() == McfunctionTypes.COMMENT || astNode.getElementType() == McfunctionTypes.NEWLINE)
            return;

        while (astNode.getElementType() != McfunctionTypes.ARGUMENT && astNode.getTreeParent() != null) {
            if(astNode.getTreePrev() != null)
                return;

            astNode = astNode.getTreeParent();
        }

        if (astNode.getElementType() != McfunctionTypes.ARGUMENT)
            return;

        String value = astNode.getText();

        if (value.equals("give")) {

            ASTNode two = astNode;
            while (!(two.getElementType() == McfunctionTypes.COMMAND) && two.getTreeParent() != null)
                two = two.getTreeParent();


            holder.createErrorAnnotation(astNode,two.getText());
        }

    }
}
