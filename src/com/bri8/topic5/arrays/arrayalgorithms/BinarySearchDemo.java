package com.bri8.topic5.arrays.arrayalgorithms;

// Session 5, Slide 68: Binary search with java.util.Arrays.binarySearch
// The array must be sorted before a binary search.
public class BinarySearchDemo {

    public static void main(String[] args) {
        int[] list = {2, 4, 7, 10, 11, 45, 50, 59, 60, 66, 69, 70, 79};

        System.out.println("1. Index is " + java.util.Arrays.binarySearch(list, 11));  // 4
        System.out.println("2. Index is " + java.util.Arrays.binarySearch(list, 12));  // -6

        char[] chars = {'a', 'c', 'g', 'x', 'y', 'z'};
        System.out.println("3. Index is " + java.util.Arrays.binarySearch(chars, 'a')); // 0
        System.out.println("4. Index is " + java.util.Arrays.binarySearch(chars, 't')); // -4

        // A negative result means "not found". The insertion point is (-result - 1).
        int result = java.util.Arrays.binarySearch(list, 12);
        System.out.println("12 would be inserted at index " + (-result - 1));
    }
}
