package com.bri8.topic5.arrays.arraymethods;

// Session 5, Slide 60: Passing an array to a method
// The reference of the array is passed, so the method can read all elements.
public class PassArrayToMethodDemo {

    public static void main(String[] args) {
        printArray(new int[]{3, 1, 2, 6, 4, 2});
    }

    public static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
}
