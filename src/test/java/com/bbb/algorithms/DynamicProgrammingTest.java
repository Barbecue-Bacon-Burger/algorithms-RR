package com.bbb.algorithms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DynamicProgrammingTest {

    @Test
    public void testBothEmptyStrings() {
        assertEquals(0, DynamicProgramming.getMaxSubstringLen("", ""));
    }

    @Test
    public void oneEmptyStringTest() {
        assertEquals(0, DynamicProgramming.getMaxSubstringLen("abc", ""));
        assertEquals(0, DynamicProgramming.getMaxSubstringLen("", "def"));
    }

    @Test
    public void noCommonSubstringTest() {
        assertEquals(0, DynamicProgramming.getMaxSubstringLen("abc", "def"));
    }

    @Test
    public void commonSubstringTest() {
        assertEquals(4, DynamicProgramming.getMaxSubstringLen("abcdxyz", "xyzabcd"));
    }

    @Test
    public void partialCommonSubstringTest() {
        assertEquals(3, DynamicProgramming.getMaxSubstringLen("ababc", "bab"));
    }
}
