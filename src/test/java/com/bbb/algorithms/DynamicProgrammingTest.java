package com.bbb.algorithms;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DynamicProgrammingTest {

    @Test
    void bothEmptyStringsTest() {
        assertEquals(0, DynamicProgramming.getMaxSubstringLen("", ""));
    }

    @Test
    void oneEmptyStringTest() {
        assertEquals(0, DynamicProgramming.getMaxSubstringLen("abc", ""));
        assertEquals(0, DynamicProgramming.getMaxSubstringLen("", "def"));
    }

    @Test
    void noCommonSubstringTest() {
        assertEquals(0, DynamicProgramming.getMaxSubstringLen("abc", "def"));
    }

    @Test
    void commonSubstringTest() {
        assertEquals(4, DynamicProgramming.getMaxSubstringLen("abcdxyz", "xyzabcd"));
    }

    @Test
    void partialCommonSubstringTest() {
        assertEquals(3, DynamicProgramming.getMaxSubstringLen("ababc", "bab"));
    }
}
