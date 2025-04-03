package com.bbb.algorithms.sorting.impl;

import com.bbb.algorithms.sorting.Sorting;
import java.util.Random;

public class QuickSort implements Sorting {
    public void intSort(int[] numbers) {
        sort(numbers, 0, numbers.length - 1);
    }

    private void sort(int[] array, int left, int right) {
        if (left < right) {
            // Partitions the array around the pivot element, splitting it into elements less than and greater than the pivot.
            int pivotIndex = partition(array, left, right);
            // Recursively sorts the left and right parts of the array.
            sort(array, left, pivotIndex - 1);
            sort(array, pivotIndex + 1, right);
        }
    }

    private int partition(int[] array, int left, int right) {
        // Choose a pivot element.
        // Selecting a random pivot increases the likelihood of encountering the best-case scenario.
        Random random = new Random();
        int randomNum = left + random.nextInt(right - left + 1);
        // Swap the pivot element with the last element of the array.
        int temp = array[randomNum];
        array[randomNum] = array[right];
        array[right] = temp;
        int pivot = array[right];

        int boundaryIndex = left - 1;
        for (int j = left; j < right; j++) {
            // If the current element is less than or equal to the pivot, swap the elements.
            if (array[j] <= pivot) {
                boundaryIndex++;
                temp = array[boundaryIndex];
                array[boundaryIndex] = array[j];
                array[j] = temp;
            }
        }
        // Place the pivot element in its correct position within the sorted partition.
        temp = array[boundaryIndex + 1];
        array[boundaryIndex + 1] = array[right];
        array[right] = temp;
        return boundaryIndex + 1;
    }
}
