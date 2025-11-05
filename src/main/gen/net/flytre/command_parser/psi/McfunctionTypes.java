// This is a generated file. Not intended for manual editing.
package net.flytre.command_parser.psi;

import com.intellij.psi.tree.IElementType;
import com.intellij.psi.PsiElement;
import com.intellij.lang.ASTNode;
import net.flytre.command_parser.psi.impl.*;

public interface McfunctionTypes {

  IElementType ARGUMENT = new McfunctionElementType("ARGUMENT");
  IElementType COMMAND = new McfunctionElementType("COMMAND");
  IElementType ENTITY_SELECTOR = new McfunctionElementType("ENTITY_SELECTOR");
  IElementType GENERIC_ARGUMENT = new McfunctionElementType("GENERIC_ARGUMENT");
  IElementType KEY_VALUE_PAIR = new McfunctionElementType("KEY_VALUE_PAIR");
  IElementType LINE = new McfunctionElementType("LINE");
  IElementType LOCATION = new McfunctionElementType("LOCATION");
  IElementType NAMESPACE = new McfunctionElementType("NAMESPACE");
  IElementType NBT_COMPOUND = new McfunctionElementType("NBT_COMPOUND");
  IElementType NBT_LIST = new McfunctionElementType("NBT_LIST");
  IElementType PARAMETERIZED_IDENTIFIER = new McfunctionElementType("PARAMETERIZED_IDENTIFIER");
  IElementType SIMPLE_VALUE = new McfunctionElementType("SIMPLE_VALUE");
  IElementType SQUARE_ARGUMENTS = new McfunctionElementType("SQUARE_ARGUMENTS");
  IElementType VALUE = new McfunctionElementType("VALUE");

  IElementType BOOLEAN = new McfunctionTokenType("BOOLEAN");
  IElementType COLON = new McfunctionTokenType("COLON");
  IElementType COMMA = new McfunctionTokenType("COMMA");
  IElementType COMMENT = new McfunctionTokenType("COMMENT");
  IElementType DASH = new McfunctionTokenType("DASH");
  IElementType EQUAL = new McfunctionTokenType("EQUAL");
  IElementType INTEGER = new McfunctionTokenType("INTEGER");
  IElementType KEYWORD = new McfunctionTokenType("keyword");
  IElementType LEFT_CURLY_BRACE = new McfunctionTokenType("LEFT_CURLY_BRACE");
  IElementType LEFT_SQUARE_BRACKET = new McfunctionTokenType("LEFT_SQUARE_BRACKET");
  IElementType LOWERCASE_LETTER = new McfunctionTokenType("LOWERCASE_LETTER");
  IElementType NEWLINE = new McfunctionTokenType("NEWLINE");
  IElementType NUMBER = new McfunctionTokenType("NUMBER");
  IElementType PERIOD = new McfunctionTokenType("PERIOD");
  IElementType RANGE = new McfunctionTokenType("RANGE");
  IElementType RIGHT_CURLY_BRACE = new McfunctionTokenType("RIGHT_CURLY_BRACE");
  IElementType RIGHT_SQUARE_BRACKET = new McfunctionTokenType("RIGHT_SQUARE_BRACKET");
  IElementType SLASH = new McfunctionTokenType("SLASH");
  IElementType STANDARD_PUNCTUATION = new McfunctionTokenType("STANDARD_PUNCTUATION");
  IElementType STRING = new McfunctionTokenType("STRING");
  IElementType TARGET_SELECTOR = new McfunctionTokenType("TARGET_SELECTOR");
  IElementType UNDERSCORE = new McfunctionTokenType("UNDERSCORE");
  IElementType UPPERCASE_LETTER = new McfunctionTokenType("UPPERCASE_LETTER");

  class Factory {
    public static PsiElement createElement(ASTNode node) {
      IElementType type = node.getElementType();
      if (type == ARGUMENT) {
        return new McfunctionArgumentImpl(node);
      }
      else if (type == COMMAND) {
        return new McfunctionCommandImpl(node);
      }
      else if (type == ENTITY_SELECTOR) {
        return new McfunctionEntitySelectorImpl(node);
      }
      else if (type == GENERIC_ARGUMENT) {
        return new McfunctionGenericArgumentImpl(node);
      }
      else if (type == KEY_VALUE_PAIR) {
        return new McfunctionKeyValuePairImpl(node);
      }
      else if (type == LINE) {
        return new McfunctionLineImpl(node);
      }
      else if (type == LOCATION) {
        return new McfunctionLocationImpl(node);
      }
      else if (type == NAMESPACE) {
        return new McfunctionNamespaceImpl(node);
      }
      else if (type == NBT_COMPOUND) {
        return new McfunctionNbtCompoundImpl(node);
      }
      else if (type == NBT_LIST) {
        return new McfunctionNbtListImpl(node);
      }
      else if (type == PARAMETERIZED_IDENTIFIER) {
        return new McfunctionParameterizedIdentifierImpl(node);
      }
      else if (type == SIMPLE_VALUE) {
        return new McfunctionSimpleValueImpl(node);
      }
      else if (type == SQUARE_ARGUMENTS) {
        return new McfunctionSquareArgumentsImpl(node);
      }
      else if (type == VALUE) {
        return new McfunctionValueImpl(node);
      }
      throw new AssertionError("Unknown element type: " + type);
    }
  }
}
