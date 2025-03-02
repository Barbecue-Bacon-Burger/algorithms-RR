package com.bbb.algorithms;

public class SelectionSort {

    public static int[] sort(int[] numbers) {

        int position = 0;
        for (int i = 0; i < numbers.length; i++) {
            int smallestIndex = findSmallest(numbers, position);

            // Меняем местами элемент на позиции 'position' и 'smallestIndex'
            int temp = numbers[smallestIndex];
            numbers[smallestIndex] = numbers[position];
            numbers[position] = temp;

            position++;
        }
        return numbers;
    }

    public static int findSmallest(int[] numbers, int startIndex) {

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







