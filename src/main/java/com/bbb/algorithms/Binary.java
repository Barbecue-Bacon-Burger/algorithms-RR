package com.bbb.algorithms;

public class Binary {
    public static Integer binarySearch(int[] numbers, int toSearch) {
        if (numbers.length == 0) {
            return null;
        }

        int startRange = 0;
        int endRange = numbers.length - 1;

        while (startRange < endRange) {
            int mid = (startRange + endRange) / 2;
            int guess = numbers[mid];

            if (guess == toSearch) {
                return guess;
            }

            if (guess < toSearch) {
                startRange = mid + 1;
            } else {
                endRange = mid - 1;
            }
        }
        return null;
    }
}
