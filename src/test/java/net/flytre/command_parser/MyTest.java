package net.flytre.command_parser;

import com.intellij.mock.MockProjectEx;
import com.intellij.mock.MockPsiManager;
import com.intellij.openapi.project.Project;
import com.intellij.psi.PsiManager;
import com.intellij.psi.impl.PsiFileFactoryImpl;
import com.intellij.testFramework.LightVirtualFile;
import com.intellij.testFramework.ParsingTestCase;
import com.intellij.testFramework.UsefulTestCase;
import org.junit.Test;

import java.nio.charset.StandardCharsets;

public class MyTest extends UsefulTestCase {

    public void test() {
        TestDisposable disposable = new TestDisposable();
        Project project = new MockProjectEx(getTestRootDisposable());
        PsiManager psiManager = new MockPsiManager(project);
        PsiFileFactoryImpl fileFactory = new PsiFileFactoryImpl(psiManager);

        LightVirtualFile virtualFile = new LightVirtualFile("test.mcfunction", McfunctionLanguage.INSTANCE, """
                """);
        virtualFile.setCharset(StandardCharsets.UTF_8);
        fileFactory.trySetupPsiForFile(virtualFile, McfunctionLanguage.INSTANCE, true, false);
    }
}
