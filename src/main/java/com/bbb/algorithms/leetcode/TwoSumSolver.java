package com.bbb.algorithms.leetcode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.LinkedList;

class TwoSumSolver {
    private final Map<Integer, Queue<Integer>> arrayIndexMap = new HashMap<>();
    private final Integer[] resultNums = {null, null};
    private final int[] outputArr = new int[2];

    public int[] twoSum(int[] nums, int target) {
        fillArrayIndexMap(nums);

        int[] processArr = nums.clone();
        Arrays.sort(processArr);
        int boundaryIndex = findBoundaryIndex(processArr, target);

        processArr = Arrays.copyOf(processArr, boundaryIndex);

        for (int i = processArr.length - 1; i > 0; i--) {
            int currentHighNumber = processArr[i];
            if (resultNums[0] != null) {
                break;
            }
            for (int d = 0; d < i; d++) {
                int currentLowNumber = processArr[d];
                if ((currentHighNumber + currentLowNumber) == target) {
                    resultNums[0] = currentLowNumber;
                    resultNums[1] = currentHighNumber;
                    break;
                }
                if ((currentHighNumber + currentLowNumber) > target) {
                    break;
                }
            }
        }
        outputArr[0] = pollFromQueue(resultNums[0]);
        outputArr[1] = pollFromQueue(resultNums[1]);
        return outputArr;
    }

    private void fillArrayIndexMap(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            addToQueue(nums[i], i);
        }
    }

    private int findBoundaryIndex(int[] numbers, int border) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] >= border) {
                return i;
            }
        }
        return numbers.length;
    }

    private void addToQueue(Integer key, Integer value) {
        Queue<Integer> queue = arrayIndexMap.get(key);
        if (queue == null) {
            queue = new LinkedList<>();
            arrayIndexMap.put(key, queue);
        }
        queue.offer(value);
    }

    private Integer pollFromQueue(Integer key) {
        Queue<Integer> queue = arrayIndexMap.get(key);
        if (queue == null) {
            return null;
        } else {
            return queue.poll();
        }
    }
}
