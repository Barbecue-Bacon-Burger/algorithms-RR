package com.bbb.algorithms.leetcode;

import java.util.Arrays;

class TwoSumSolver {
    static private int[][] numWithIndices;
    static private int left;
    static private int right;
    static private int sum;

    public int[] twoSum(int[] nums, int target) {
        numWithIndices = new int[nums.length][2];
        for (int i = 0; i < nums.length; i++) {
            numWithIndices[i][0] = nums[i];
            numWithIndices[i][1] = i;
        }

        Arrays.sort(numWithIndices, (a, b) -> Integer.compare(a[0], b[0]));

        left = 0;
        right = nums.length - 1;

        while (left < right) {
            sum = numWithIndices[left][0] + numWithIndices[right][0];
            if (sum == target) {
                return new int[]{numWithIndices[left][1], numWithIndices[right][1]};
            }
            if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[]{};
    }
}
