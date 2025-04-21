package com.bbb.algorithms.leetcode;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ValidPalindromeTest {
    static private ValidPalindrome vp;

    @BeforeEach
    void setUp() {
        vp = new ValidPalindrome();
    }

    @Test
    public void emptyStringTest() {
        assertTrue(vp.isPalindromeV1(""));
        assertTrue(vp.isPalindromeV2(""));
    }

    @Test
    public void singleCharacterTest() {
        assertTrue(vp.isPalindromeV1("a"));
        assertTrue(vp.isPalindromeV2("a"));
    }

    @Test
    public void validPalindromeTest() {
        assertTrue(vp.isPalindromeV1("A man, a plan, a canal: Panama"));
        assertTrue(vp.isPalindromeV2("A man, a plan, a canal: Panama"));
    }

    @Test
    public void notPalindromeTest() {
        assertFalse(vp.isPalindromeV1("race a car"));
        assertFalse(vp.isPalindromeV2("race a car"));
    }

    @Test
    public void withDigitsTest() {
        assertTrue(vp.isPalindromeV1("A1B2b1a"));
        assertTrue(vp.isPalindromeV2("A1B2b1a"));
    }

    @Test
    public void onlyDigitsTest() {
        assertFalse(vp.isPalindromeV1("12345"));
        assertFalse(vp.isPalindromeV2("12345"));
        assertTrue(vp.isPalindromeV1("12321"));
        assertTrue(vp.isPalindromeV2("12321"));
    }

    @Test
    public void onlyNonAlphanumericTest() {
        assertTrue(vp.isPalindromeV1("!@#$%^&*()"));
        assertTrue(vp.isPalindromeV2("!@#$%^&*()"));
    }

    @Test
    public void mixedCaseTest() {
        assertTrue(vp.isPalindromeV1("QwEwQ"));
        assertTrue(vp.isPalindromeV2("QwEwQ"));
    }
}
