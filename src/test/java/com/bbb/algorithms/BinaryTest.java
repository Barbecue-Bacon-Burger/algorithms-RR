package com.bbb.algorithms;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class BinaryTest {
    private Binary algorithm;

    @BeforeEach
    void setUp() {
        algorithm = new Binary();
    }

    @ParameterizedTest
    @MethodSource("provideCorrectAlgorithmTestData")
    void isCorrectAlgorithmTest(int[] inputArray, int numberToFind, Integer expected) {
        Integer result = algorithm.binarySearch(inputArray, numberToFind);

        assertEquals(expected, result);
    }

    @Test
    void immediateHitTest() {
        Integer result = algorithm.binarySearch(new int[]{2, 4, 6}, 4);

        assertEquals(4, result);
    }

    @Test
    void emptyArrayTest() {
        Integer result = algorithm.binarySearch(new int[]{}, 1);

        assertNull(result);
    }

    private static Stream<Arguments> provideCorrectAlgorithmTestData() {
        return Stream.of(
                Arguments.of(new int[]{1, 2, 3, 4, 5}, 3, 3),
                Arguments.of(new int[]{1, 2, 7, 8, 9}, 6, null),
                Arguments.of(new int[]{100, 222, 333, 444, 555}, 100, 100),
                Arguments.of(new int[]{100, 222, 333, 444, 555}, 22, null)
        );
    }
}
