package com.bbb.algorithms.sorting;

import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

abstract class AbstractSortingTest {
    protected void assertSorting(int[] input, Sorting sorting){
        int[] targetArray = Arrays.copyOf(input, input.length);
        int[] expectedArray = Arrays.copyOf(input, input.length);
        Arrays.sort(expectedArray);

        sorting.intSort(targetArray);

        assertArrayEquals(expectedArray, targetArray);
    }
}
