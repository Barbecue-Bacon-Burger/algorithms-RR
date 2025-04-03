package com.bbb.algorithms.sorting;

import com.bbb.algorithms.sorting.impl.SelectionSort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

class SelectionSortTest extends AbstractSortingTest {
    private SelectionSort selectionSort;

    @BeforeEach
    void setUp() {
        selectionSort = new SelectionSort();
    }

    @ParameterizedTest
    @MethodSource("prepareArrayInputs")
    void sortingTest(int[] inputArray) {
        assertSorting(inputArray, selectionSort);
    }

    private static Stream<Arguments> prepareArrayInputs() {
        return Stream.of(
                Arguments.of(new int[]{1, 2, 3, 4, 5}),
                Arguments.of(new int[]{1}),
                Arguments.of(new int[]{}),
                Arguments.of(new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}),
                Arguments.of(new int[]{5, 4, 3, 2, 5}),
                Arguments.of(new int[]{1, 2, 3, 4, 5, 99, 24, 4578, 4356, 345, 3, 23, 76, 5, 8456, 34, 2, -1, -3345, 4, -34}),
                Arguments.of(new int[]{1, 2, 3, 4, 5, -99, 24, 4578, 4356, 345, 3, 23, 76, 5, 8456, 34, 2, -1, -3345, 4, -34}),
                Arguments.of(new int[]{1, 2, 3, 4, 5, 99, 24, 4578, -4356, 345, 3, 23, 76, 5, -8456, 34, 2, -1, -3345, 4, -34}),
                Arguments.of(new int[]{1, 2, 3, -4, 5, 99, 24, 4578, 5, 3, 23, 76, 5, 8456, 34, 2, -1, -3345, 4, -34}),
                Arguments.of(new int[]{1, 2, 3, 4, 5, 99, 24, 4356, 345, -3, 23, 76, 5, -456, 34, 2, -1, -3345, 4, -34})
        );
    }
}
