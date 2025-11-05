package net.flytre.command_parser;

import com.intellij.lang.annotation.AnnotationHolder;
import com.intellij.lang.annotation.ExternalAnnotator;
import com.intellij.openapi.editor.Editor;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiFile;
import com.intellij.psi.PsiRecursiveElementWalkingVisitor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class McfunctionExternalAnnotator extends ExternalAnnotator<McfunctionExternalAnnotator.Info, McfunctionExternalAnnotator.AnnotationResultType> {


    @Override
    public @Nullable McfunctionExternalAnnotator.Info collectInformation(@NotNull PsiFile file) {
        return new Info();
    }

    @Override
    public @Nullable McfunctionExternalAnnotator.Info collectInformation(@NotNull PsiFile file, @NotNull Editor editor, boolean hasErrors) {
        return new Info();
    }

    @Override
    public @Nullable McfunctionExternalAnnotator.AnnotationResultType doAnnotate(Info collectedInfo) {
        return new AnnotationResultType();
    }

    @Override
    public void apply(@NotNull PsiFile file, AnnotationResultType annotationResult, @NotNull AnnotationHolder holder) {
        file.accept(new PsiRecursiveElementWalkingVisitor() {
            @Override
            public void visitElement(@NotNull PsiElement element) {
                super.visitElement(element);
            }
        });

        var x = new Info().test();
    }

    public static class Info {

        int test() {
            return 1;
        }

    }

    public static class AnnotationResultType {

    }
}
