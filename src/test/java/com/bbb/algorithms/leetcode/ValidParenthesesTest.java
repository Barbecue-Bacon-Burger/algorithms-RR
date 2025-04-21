package com.bbb.algorithms.leetcode;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class ValidParenthesesTest {
    static private ValidParentheses vp;

    @BeforeEach
    void setUp() {
        vp = new ValidParentheses();
    }

    @Test
    void emptyStringTest() {
        assertTrue(vp.isValid(""));
    }

    @Test
    void singleCharacterTest() {
        assertFalse(vp.isValid("["));
        assertFalse(vp.isValid(")"));
        assertFalse(vp.isValid("}"));
        assertFalse(vp.isValid("("));
        assertFalse(vp.isValid("{"));
    }

    @Test
    void validNonNestedTest() {
        assertTrue(vp.isValid("()"));
        assertTrue(vp.isValid("[]"));
        assertTrue(vp.isValid("{}"));
    }

    @Test
    void validNestedTest() {
        assertTrue(vp.isValid("({[]})"));
        assertTrue(vp.isValid("([]{})"));
        assertTrue(vp.isValid("{[()]}"));
    }

    @Test
    void invalidOrderTest() {
        assertFalse(vp.isValid("(]"));
        assertFalse(vp.isValid("({[})]"));
        assertFalse(vp.isValid("{[}]"));
        assertFalse(vp.isValid("[)"));
        assertFalse(vp.isValid("{]"));
    }

    @Test
    void unbalancedCaseTest() {
        assertFalse(vp.isValid("("));
        assertFalse(vp.isValid("(()"));
        assertFalse(vp.isValid("{(}"));
        assertFalse(vp.isValid("{{}"));
        assertFalse(vp.isValid("[[}"));
    }

    @Test
    void complexValidCaseTest() {
        assertTrue(vp.isValid("()[]{}(([])){[()][]}"));
        assertTrue(vp.isValid("({})[]"));
    }

    @Test
    void complexInvalidCaseTest() {
        assertFalse(vp.isValid("()[{)}]"));
        assertFalse(vp.isValid("({[}])"));
    }

    @Test
    void invalidCharactersTest() {
        assertFalse(vp.isValid("(a)"));
        assertFalse(vp.isValid("[1]"));
    }

    @Test
    void startsWithClosingBracketTest() {
        assertFalse(vp.isValid(")"));
        assertFalse(vp.isValid("]abc"));
        assertFalse(vp.isValid("}()"));
    }

    @Test
    void extraClosingBracketTest() {
        assertFalse(vp.isValid("()]"));
        assertFalse(vp.isValid("{}}"));
        assertFalse(vp.isValid("[]]"));
    }
}
