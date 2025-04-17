package com.bbb.algorithms.leetcode;

public class MaxProfitFinder {
    public int maxProfit(int[] prices) {
        if (prices.length == 0) {
            return 0;
        }
        int minBuyPrice = prices[0];
        int maxProfit = 0;

        for (int i = 1; i < prices.length; i++) {
            int diff = prices[i] - minBuyPrice;

            if (diff > maxProfit) {
                maxProfit = diff;
            }
            if (minBuyPrice > prices[i]) {
                minBuyPrice = prices[i];
            }
        }
        return maxProfit;
    }
}
