package com.bbb.algorithms.leetcode;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TwoSumSolverTest {
    static private TwoSumSolver solver;
    static private int[] expected;

    @BeforeEach
    void setUp() {
        solver = new TwoSumSolver();
    }

    @Test
    void isCorrectAlgorithmTest() {
        int[] nums = {2, 7, 11, 15, 22, 44, 77, 44, 222, 1, 73, 11, 88, 142, 91};
        int target = 78;
        expected = new int[]{9, 6};

        int[] result = solver.twoSum(nums, target);

        assertArrayEquals(expected, result);
    }

    @Test
    void noSolutionTest() {
        int[] nums = {1, 3, 5, 8};
        int target = 10;

        int[] result = solver.twoSum(nums, target);

        assertEquals(0, result.length);
    }

    @Test
    void emptyArrayTest() {
        int[] nums = {};
        int target = 5;

        int[] result = solver.twoSum(nums, target);

        assertEquals(0, result.length);
    }

    @Test
    void singleElementTest() {
        int[] nums = {1};
        int target = 1;

        int[] result = solver.twoSum(nums, target);

        assertEquals(0, result.length);
    }

    @Test
    void duplicateNumbersTest() {
        int[] nums = {3, 3};
        int target = 6;
        expected = new int[]{0, 1};

        int[] result = solver.twoSum(nums, target);

        assertArrayEquals(expected, result);
    }

    @Test
    void negativeNumbersTest() {
        int[] nums = {-3, 4, 3, 90};
        int target = 1;
        expected = new int[]{0, 1};

        int[] result = solver.twoSum(nums, target);

        assertArrayEquals(expected, result);
    }
}
