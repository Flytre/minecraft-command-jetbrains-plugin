package net.flytre.command_parser;

import com.intellij.testFramework.ParsingTestCase;

public class McfunctionParsingTest extends ParsingTestCase {

    public McfunctionParsingTest() {
        super("","mcfunction",new McfunctionParserDefinition());
    }


    public void testThis() {

    }

    @Override
    protected String getTestDataPath() {
        return "src/test/testData";
    }

    @Override
    protected boolean skipSpaces() {
        return false;
    }

    @Override
    protected boolean includeRanges() {
        return true;
    }
}
