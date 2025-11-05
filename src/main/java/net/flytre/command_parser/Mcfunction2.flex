package net.flytre.command_parser;

import com.intellij.lexer.FlexLexer;
import com.intellij.psi.tree.IElementType;
import net.flytre.command_parser.psi.McfunctionTypes;
import com.intellij.psi.TokenType;


%%

%class McfunctionLexer
%implements FlexLexer
%unicode
%function advance
%type IElementType
%eof{  return;
%eof}

NEWLINE=\n
COMMENT=#[^\n\r]*
BOOLEAN=true|false
TARGET_SELECTOR=@(a|e|r|s|p)
STRING=('([^'\\]|\\.)*')| (\"([^\"\\]|\\.)*\")
INTEGER=-?\d+
NUMBER=-?\d+(\.\d+)?
RANGE=((-?\d+)?\.\.(-?\d+))|(-?\d+\.\.)
LOWERCASE_LETTER=[a-z]
UPPERCASE_LETTER=[A-Z]
WHITE_SPACE=[\ \t]
LEFT_SQUARE_BRACKET=\[
RIGHT_SQUARE_BRACKET=\]
COMMA=,
EQUAL==
LEFT_CURLY_BRACE=\{
RIGHT_CURLY_BRACE=}
COLON=:
PERIOD=\.
DASH=-
UNDERSCORE=_
SLASH=\/
OTHER_CHAR=[^a-zA-Z0-9\[\]{},=-_]

%state WAITING_VALUE

%%
<YYINITIAL> {NEWLINE}                           { yybegin(YYINITIAL); return McfunctionTypes.NEWLINE; }
<YYINITIAL> {COMMENT}                           { yybegin(YYINITIAL); return McfunctionTypes.COMMENT; }
<YYINITIAL> {BOOLEAN}                           { yybegin(YYINITIAL); return McfunctionTypes.BOOLEAN; }
<YYINITIAL> {TARGET_SELECTOR}                   { yybegin(YYINITIAL); return McfunctionTypes.TARGET_SELECTOR; }
<YYINITIAL> {STRING}                            { yybegin(YYINITIAL); return McfunctionTypes.STRING; }
<YYINITIAL> {INTEGER}                           { yybegin(YYINITIAL); return McfunctionTypes.INTEGER; }
<YYINITIAL> {NUMBER}                            { yybegin(YYINITIAL); return McfunctionTypes.NUMBER; }
<YYINITIAL> {RANGE}                             { yybegin(YYINITIAL); return McfunctionTypes.RANGE; }
<YYINITIAL> {LOWERCASE_LETTER}                  { yybegin(YYINITIAL); return McfunctionTypes.LOWERCASE_LETTER; }
<YYINITIAL> {UPPERCASE_LETTER}                  { yybegin(YYINITIAL); return McfunctionTypes.UPPERCASE_LETTER; }
<YYINITIAL> {WHITE_SPACE}                       { yybegin(YYINITIAL); return TokenType.WHITE_SPACE; }
<YYINITIAL> {LEFT_SQUARE_BRACKET}               { yybegin(YYINITIAL); return McfunctionTypes.LEFT_SQUARE_BRACKET; }
<YYINITIAL> {RIGHT_SQUARE_BRACKET}              { yybegin(YYINITIAL); return McfunctionTypes.RIGHT_SQUARE_BRACKET; }
<YYINITIAL> {COMMA}                             { yybegin(YYINITIAL); return McfunctionTypes.COMMA; }
<YYINITIAL> {EQUAL}                             { yybegin(YYINITIAL); return McfunctionTypes.EQUAL; }
<YYINITIAL> {LEFT_CURLY_BRACE}                  { yybegin(YYINITIAL); return McfunctionTypes.LEFT_CURLY_BRACE; }
<YYINITIAL> {RIGHT_CURLY_BRACE}                 { yybegin(YYINITIAL); return McfunctionTypes.RIGHT_CURLY_BRACE; }
<YYINITIAL> {COLON}                             { yybegin(YYINITIAL); return McfunctionTypes.COLON; }
<YYINITIAL> {PERIOD}                            { yybegin(YYINITIAL); return McfunctionTypes.PERIOD; }
<YYINITIAL> {DASH}                              { yybegin(YYINITIAL); return McfunctionTypes.DASH; }
<YYINITIAL> {UNDERSCORE}                        { yybegin(YYINITIAL); return McfunctionTypes.UNDERSCORE; }
<YYINITIAL> {OTHER_CHAR}                        { yybegin(YYINITIAL); return McfunctionTypes.OTHER_CHAR; }
[^]                                             { return TokenType.BAD_CHARACTER; }
