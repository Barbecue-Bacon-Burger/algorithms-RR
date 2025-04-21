package com.bbb.algorithms.leetcode;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MaxProfitFinderTest {
    static private MaxProfitFinder finder;

    @BeforeEach
    public void setUp() {
        finder = new MaxProfitFinder();
    }

    @Test
    public void emptyArrayTest() {
        int[] prices = {};

        int result = finder.maxProfit(prices);

        assertEquals(0, result);
    }

    @Test
    public void allSamePricesTest() {
        int[] prices = {3, 3, 3, 3};

        int result = finder.maxProfit(prices);

        assertEquals(0, result);
    }

    @Test
    public void singleElementArrayTest() {
        int[] prices = {5};

        int result = finder.maxProfit(prices);

        assertEquals(0, result);
    }

    @Test
    public void mixedPricesTest() {
        int[] prices = {7, 1, 5, 3, 6, 4};

        int result = finder.maxProfit(prices);

        assertEquals(5, result, "(buy at 1, sell at 6)");
    }

    @Test
    public void increasingPricesTest() {
        int[] prices = {1, 2, 3, 4, 5};

        int result = finder.maxProfit(prices);

        assertEquals(4, result);
    }

    @Test
    public void decreasingPricesTest() {
        int[] prices = {7, 6, 4, 3, 1};

        int result = finder.maxProfit(prices);

        assertEquals(0, result);
    }
}
