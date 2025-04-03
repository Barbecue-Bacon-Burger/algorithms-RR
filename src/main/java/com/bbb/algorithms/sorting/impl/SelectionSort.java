package com.bbb.algorithms.sorting.impl;

import com.bbb.algorithms.sorting.Sorting;

public class SelectionSort implements Sorting {
    public void intSort(int[] numbers) {
        for (int position = 0; position < numbers.length; position++) {
            int smallestIndex = findSmallest(numbers, position);

            // Swap the element at positions 'position' and 'smallestIndex'
            int temp = numbers[smallestIndex];
            numbers[smallestIndex] = numbers[position];
            numbers[position] = temp;
        }
    }

    private int findSmallest(int[] numbers, int startIndex) {
        int smallest = numbers[startIndex];
        int smallestIndex = startIndex;

        for (int i = startIndex + 1; i < numbers.length; i++) {
            if (numbers[i] < smallest) {
                smallest = numbers[i];
                smallestIndex = i;
            }
        }
        return smallestIndex;
    }
}
