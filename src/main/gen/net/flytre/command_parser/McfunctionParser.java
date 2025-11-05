// This is a generated file. Not intended for manual editing.
package net.flytre.command_parser;

import com.intellij.lang.PsiBuilder;
import com.intellij.lang.PsiBuilder.Marker;
import static net.flytre.command_parser.psi.McfunctionTypes.*;
import static com.intellij.lang.parser.GeneratedParserUtilBase.*;
import com.intellij.psi.tree.IElementType;
import com.intellij.lang.ASTNode;
import com.intellij.psi.tree.TokenSet;
import com.intellij.lang.PsiParser;
import com.intellij.lang.LightPsiParser;

@SuppressWarnings({"SimplifiableIfStatement", "UnusedAssignment"})
public class McfunctionParser implements PsiParser, LightPsiParser {

  public ASTNode parse(IElementType t, PsiBuilder b) {
    parseLight(t, b);
    return b.getTreeBuilt();
  }

  public void parseLight(IElementType t, PsiBuilder b) {
    boolean r;
    b = adapt_builder_(t, b, this, null);
    Marker m = enter_section_(b, 0, _COLLAPSE_, null);
    r = parse_root_(t, b);
    exit_section_(b, 0, m, t, r, true, TRUE_CONDITION);
  }

  protected boolean parse_root_(IElementType t, PsiBuilder b) {
    return parse_root_(t, b, 0);
  }

  static boolean parse_root_(IElementType t, PsiBuilder b, int l) {
    return mcfunctionFile(b, l + 1);
  }

  /* ********************************************************** */
  // entity_selector | location | parameterized_identifier | RANGE | NUMBER | INTEGER | BOOLEAN | nbt_compound | STRING | generic_argument
  public static boolean argument(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "argument")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, ARGUMENT, "<argument>");
    r = entity_selector(b, l + 1);
    if (!r) r = location(b, l + 1);
    if (!r) r = parameterized_identifier(b, l + 1);
    if (!r) r = consumeToken(b, RANGE);
    if (!r) r = consumeToken(b, NUMBER);
    if (!r) r = consumeToken(b, INTEGER);
    if (!r) r = consumeToken(b, BOOLEAN);
    if (!r) r = nbt_compound(b, l + 1);
    if (!r) r = consumeToken(b, STRING);
    if (!r) r = generic_argument(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // argument+
  public static boolean command(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "command")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, COMMAND, "<command>");
    r = argument(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!argument(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "command", c)) break;
    }
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // TARGET_SELECTOR (square_arguments)?
  public static boolean entity_selector(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "entity_selector")) return false;
    if (!nextTokenIs(b, TARGET_SELECTOR)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, TARGET_SELECTOR);
    r = r && entity_selector_1(b, l + 1);
    exit_section_(b, m, ENTITY_SELECTOR, r);
    return r;
  }

  // (square_arguments)?
  private static boolean entity_selector_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "entity_selector_1")) return false;
    entity_selector_1_0(b, l + 1);
    return true;
  }

  // (square_arguments)
  private static boolean entity_selector_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "entity_selector_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = square_arguments(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // (LOWERCASE_LETTER | UNDERSCORE | STANDARD_PUNCTUATION | EQUAL | DASH | PERIOD | LEFT_CURLY_BRACE | RIGHT_SQUARE_BRACKET | LEFT_SQUARE_BRACKET | RIGHT_CURLY_BRACE | UPPERCASE_LETTER)+ (square_arguments)? nbt_compound?
  public static boolean generic_argument(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "generic_argument")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, GENERIC_ARGUMENT, "<generic argument>");
    r = generic_argument_0(b, l + 1);
    r = r && generic_argument_1(b, l + 1);
    r = r && generic_argument_2(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // (LOWERCASE_LETTER | UNDERSCORE | STANDARD_PUNCTUATION | EQUAL | DASH | PERIOD | LEFT_CURLY_BRACE | RIGHT_SQUARE_BRACKET | LEFT_SQUARE_BRACKET | RIGHT_CURLY_BRACE | UPPERCASE_LETTER)+
  private static boolean generic_argument_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "generic_argument_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = generic_argument_0_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!generic_argument_0_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "generic_argument_0", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // LOWERCASE_LETTER | UNDERSCORE | STANDARD_PUNCTUATION | EQUAL | DASH | PERIOD | LEFT_CURLY_BRACE | RIGHT_SQUARE_BRACKET | LEFT_SQUARE_BRACKET | RIGHT_CURLY_BRACE | UPPERCASE_LETTER
  private static boolean generic_argument_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "generic_argument_0_0")) return false;
    boolean r;
    r = consumeToken(b, LOWERCASE_LETTER);
    if (!r) r = consumeToken(b, UNDERSCORE);
    if (!r) r = consumeToken(b, STANDARD_PUNCTUATION);
    if (!r) r = consumeToken(b, EQUAL);
    if (!r) r = consumeToken(b, DASH);
    if (!r) r = consumeToken(b, PERIOD);
    if (!r) r = consumeToken(b, LEFT_CURLY_BRACE);
    if (!r) r = consumeToken(b, RIGHT_SQUARE_BRACKET);
    if (!r) r = consumeToken(b, LEFT_SQUARE_BRACKET);
    if (!r) r = consumeToken(b, RIGHT_CURLY_BRACE);
    if (!r) r = consumeToken(b, UPPERCASE_LETTER);
    return r;
  }

  // (square_arguments)?
  private static boolean generic_argument_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "generic_argument_1")) return false;
    generic_argument_1_0(b, l + 1);
    return true;
  }

  // (square_arguments)
  private static boolean generic_argument_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "generic_argument_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = square_arguments(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // nbt_compound?
  private static boolean generic_argument_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "generic_argument_2")) return false;
    nbt_compound(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // keyword EQUAL simple_value
  public static boolean key_value_pair(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "key_value_pair")) return false;
    if (!nextTokenIs(b, KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, KEYWORD, EQUAL);
    r = r && simple_value(b, l + 1);
    exit_section_(b, m, KEY_VALUE_PAIR, r);
    return r;
  }

  /* ********************************************************** */
  // (COMMENT | command)?
  public static boolean line(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "line")) return false;
    Marker m = enter_section_(b, l, _NONE_, LINE, "<line>");
    line_0(b, l + 1);
    exit_section_(b, l, m, true, false, null);
    return true;
  }

  // COMMENT | command
  private static boolean line_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "line_0")) return false;
    boolean r;
    r = consumeToken(b, COMMENT);
    if (!r) r = command(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // namespace ((LOWERCASE_LETTER | UNDERSCORE )+ SLASH)+ (LOWERCASE_LETTER | UNDERSCORE )+
  public static boolean location(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "location")) return false;
    if (!nextTokenIs(b, "<location>", LOWERCASE_LETTER, UNDERSCORE)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, LOCATION, "<location>");
    r = namespace(b, l + 1);
    r = r && location_1(b, l + 1);
    r = r && location_2(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // ((LOWERCASE_LETTER | UNDERSCORE )+ SLASH)+
  private static boolean location_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "location_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = location_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!location_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "location_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // (LOWERCASE_LETTER | UNDERSCORE )+ SLASH
  private static boolean location_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "location_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = location_1_0_0(b, l + 1);
    r = r && consumeToken(b, SLASH);
    exit_section_(b, m, null, r);
    return r;
  }

  // (LOWERCASE_LETTER | UNDERSCORE )+
  private static boolean location_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "location_1_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = location_1_0_0_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!location_1_0_0_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "location_1_0_0", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // LOWERCASE_LETTER | UNDERSCORE
  private static boolean location_1_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "location_1_0_0_0")) return false;
    boolean r;
    r = consumeToken(b, LOWERCASE_LETTER);
    if (!r) r = consumeToken(b, UNDERSCORE);
    return r;
  }

  // (LOWERCASE_LETTER | UNDERSCORE )+
  private static boolean location_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "location_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = location_2_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!location_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "location_2", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // LOWERCASE_LETTER | UNDERSCORE
  private static boolean location_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "location_2_0")) return false;
    boolean r;
    r = consumeToken(b, LOWERCASE_LETTER);
    if (!r) r = consumeToken(b, UNDERSCORE);
    return r;
  }

  /* ********************************************************** */
  // (line NEWLINE)* line?
  static boolean mcfunctionFile(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "mcfunctionFile")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = mcfunctionFile_0(b, l + 1);
    r = r && mcfunctionFile_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // (line NEWLINE)*
  private static boolean mcfunctionFile_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "mcfunctionFile_0")) return false;
    while (true) {
      int c = current_position_(b);
      if (!mcfunctionFile_0_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "mcfunctionFile_0", c)) break;
    }
    return true;
  }

  // line NEWLINE
  private static boolean mcfunctionFile_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "mcfunctionFile_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = line(b, l + 1);
    r = r && consumeToken(b, NEWLINE);
    exit_section_(b, m, null, r);
    return r;
  }

  // line?
  private static boolean mcfunctionFile_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "mcfunctionFile_1")) return false;
    line(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // (LOWERCASE_LETTER | UNDERSCORE )+ COLON
  public static boolean namespace(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "namespace")) return false;
    if (!nextTokenIs(b, "<namespace>", LOWERCASE_LETTER, UNDERSCORE)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, NAMESPACE, "<namespace>");
    r = namespace_0(b, l + 1);
    r = r && consumeToken(b, COLON);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // (LOWERCASE_LETTER | UNDERSCORE )+
  private static boolean namespace_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "namespace_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = namespace_0_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!namespace_0_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "namespace_0", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // LOWERCASE_LETTER | UNDERSCORE
  private static boolean namespace_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "namespace_0_0")) return false;
    boolean r;
    r = consumeToken(b, LOWERCASE_LETTER);
    if (!r) r = consumeToken(b, UNDERSCORE);
    return r;
  }

  /* ********************************************************** */
  // LEFT_CURLY_BRACE ((STRING COLON value COMMA)+)? STRING COLON value RIGHT_CURLY_BRACE
  public static boolean nbt_compound(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nbt_compound")) return false;
    if (!nextTokenIs(b, LEFT_CURLY_BRACE)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, LEFT_CURLY_BRACE);
    r = r && nbt_compound_1(b, l + 1);
    r = r && consumeTokens(b, 0, STRING, COLON);
    r = r && value(b, l + 1);
    r = r && consumeToken(b, RIGHT_CURLY_BRACE);
    exit_section_(b, m, NBT_COMPOUND, r);
    return r;
  }

  // ((STRING COLON value COMMA)+)?
  private static boolean nbt_compound_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nbt_compound_1")) return false;
    nbt_compound_1_0(b, l + 1);
    return true;
  }

  // (STRING COLON value COMMA)+
  private static boolean nbt_compound_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nbt_compound_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = nbt_compound_1_0_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!nbt_compound_1_0_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "nbt_compound_1_0", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // STRING COLON value COMMA
  private static boolean nbt_compound_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nbt_compound_1_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, STRING, COLON);
    r = r && value(b, l + 1);
    r = r && consumeToken(b, COMMA);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // LEFT_SQUARE_BRACKET (((value COMMA)+)? value)? RIGHT_SQUARE_BRACKET
  public static boolean nbt_list(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nbt_list")) return false;
    if (!nextTokenIs(b, LEFT_SQUARE_BRACKET)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, LEFT_SQUARE_BRACKET);
    r = r && nbt_list_1(b, l + 1);
    r = r && consumeToken(b, RIGHT_SQUARE_BRACKET);
    exit_section_(b, m, NBT_LIST, r);
    return r;
  }

  // (((value COMMA)+)? value)?
  private static boolean nbt_list_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nbt_list_1")) return false;
    nbt_list_1_0(b, l + 1);
    return true;
  }

  // ((value COMMA)+)? value
  private static boolean nbt_list_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nbt_list_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = nbt_list_1_0_0(b, l + 1);
    r = r && value(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // ((value COMMA)+)?
  private static boolean nbt_list_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nbt_list_1_0_0")) return false;
    nbt_list_1_0_0_0(b, l + 1);
    return true;
  }

  // (value COMMA)+
  private static boolean nbt_list_1_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nbt_list_1_0_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = nbt_list_1_0_0_0_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!nbt_list_1_0_0_0_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "nbt_list_1_0_0_0", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // value COMMA
  private static boolean nbt_list_1_0_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nbt_list_1_0_0_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = value(b, l + 1);
    r = r && consumeToken(b, COMMA);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // namespace? (LOWERCASE_LETTER | UNDERSCORE )+ (square_arguments)? nbt_compound?
  public static boolean parameterized_identifier(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "parameterized_identifier")) return false;
    if (!nextTokenIs(b, "<parameterized identifier>", LOWERCASE_LETTER, UNDERSCORE)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, PARAMETERIZED_IDENTIFIER, "<parameterized identifier>");
    r = parameterized_identifier_0(b, l + 1);
    r = r && parameterized_identifier_1(b, l + 1);
    r = r && parameterized_identifier_2(b, l + 1);
    r = r && parameterized_identifier_3(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // namespace?
  private static boolean parameterized_identifier_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "parameterized_identifier_0")) return false;
    namespace(b, l + 1);
    return true;
  }

  // (LOWERCASE_LETTER | UNDERSCORE )+
  private static boolean parameterized_identifier_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "parameterized_identifier_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = parameterized_identifier_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!parameterized_identifier_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "parameterized_identifier_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // LOWERCASE_LETTER | UNDERSCORE
  private static boolean parameterized_identifier_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "parameterized_identifier_1_0")) return false;
    boolean r;
    r = consumeToken(b, LOWERCASE_LETTER);
    if (!r) r = consumeToken(b, UNDERSCORE);
    return r;
  }

  // (square_arguments)?
  private static boolean parameterized_identifier_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "parameterized_identifier_2")) return false;
    parameterized_identifier_2_0(b, l + 1);
    return true;
  }

  // (square_arguments)
  private static boolean parameterized_identifier_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "parameterized_identifier_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = square_arguments(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // nbt_compound?
  private static boolean parameterized_identifier_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "parameterized_identifier_3")) return false;
    nbt_compound(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // BOOLEAN | RANGE | keyword | NUMBER
  public static boolean simple_value(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "simple_value")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, SIMPLE_VALUE, "<simple value>");
    r = consumeToken(b, BOOLEAN);
    if (!r) r = consumeToken(b, RANGE);
    if (!r) r = consumeToken(b, KEYWORD);
    if (!r) r = consumeToken(b, NUMBER);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // LEFT_SQUARE_BRACKET ((key_value_pair COMMA)+)? key_value_pair RIGHT_SQUARE_BRACKET
  public static boolean square_arguments(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "square_arguments")) return false;
    if (!nextTokenIs(b, LEFT_SQUARE_BRACKET)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, LEFT_SQUARE_BRACKET);
    r = r && square_arguments_1(b, l + 1);
    r = r && key_value_pair(b, l + 1);
    r = r && consumeToken(b, RIGHT_SQUARE_BRACKET);
    exit_section_(b, m, SQUARE_ARGUMENTS, r);
    return r;
  }

  // ((key_value_pair COMMA)+)?
  private static boolean square_arguments_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "square_arguments_1")) return false;
    square_arguments_1_0(b, l + 1);
    return true;
  }

  // (key_value_pair COMMA)+
  private static boolean square_arguments_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "square_arguments_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = square_arguments_1_0_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!square_arguments_1_0_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "square_arguments_1_0", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // key_value_pair COMMA
  private static boolean square_arguments_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "square_arguments_1_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = key_value_pair(b, l + 1);
    r = r && consumeToken(b, COMMA);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // nbt_compound | nbt_list | NUMBER | BOOLEAN | STRING
  public static boolean value(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "value")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, VALUE, "<value>");
    r = nbt_compound(b, l + 1);
    if (!r) r = nbt_list(b, l + 1);
    if (!r) r = consumeToken(b, NUMBER);
    if (!r) r = consumeToken(b, BOOLEAN);
    if (!r) r = consumeToken(b, STRING);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

}
