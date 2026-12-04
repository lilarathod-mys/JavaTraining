package com.bri8.topic5.arrays.arrayalgorithms;

// Session 5, Slide 64: Returning an array from a method
import java.util.Arrays;

public class ReverseArrayDemo {

    public static void main(String[] args) {
        int[] list1 = {1, 2, 3, 4, 5, 6};
        int[] list2 = reverse(list1);

        System.out.println("Original: " + Arrays.toString(list1));
        System.out.println("Reversed: " + Arrays.toString(list2));
    }

    public static int[] reverse(int[] list) {
        int[] result = new int[list.length];

        for (int i = 0, j = result.length - 1; i < list.length; i++, j--) {
            result[j] = list[i];
        }
        return result;
    }
}
