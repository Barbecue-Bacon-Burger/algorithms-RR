package com.bbb.algorithms.recursion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RecursionTest {
    @Test
    void sumAllTreeValuesTest() {
        TreeMaker tree = TreeMaker.nakeTree();
        int sum = Recursion.sumAllTreeValues(tree);
        // 1 + 22 + 33 + 44 + 55 + 66 + 77 = 298
        assertEquals(298, sum);
    }

    @Test
    void sumAllArrValuesTest() {
        int[] values = {1, 2, 3, 4, 5};
        int sum = Recursion.sumAllArrValues(values, 0);
        assertEquals(15, sum);

        // Test for empty array
        int[] empty = {};
        sum = Recursion.sumAllArrValues(empty, 0);
        assertEquals(0, sum);

        // Test sum starting from a non-zero index
        int[] arr = {10, 20, 30, 40};
        sum = Recursion.sumAllArrValues(arr, 2);  // 30 + 40 = 70
        assertEquals(70, sum);
    }
}
