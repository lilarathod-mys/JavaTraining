package com.bri8.topic5.arrays.arraymethods;

// Session 5, Slide 69: Arrays.equals, Arrays.fill and Arrays.toString
import java.util.Arrays;

public class ArraysEqualsFillToStringDemo {

    public static void main(String[] args) {
        int[] list1 = {2, 4, 7, 10};
        int[] list2 = {2, 4, 7, 10};
        int[] list3 = {4, 2, 7, 10};

        System.out.println("list1 equals list2: " + Arrays.equals(list1, list2)); // true
        System.out.println("list2 equals list3: " + Arrays.equals(list2, list3)); // false

        int[] filled = {2, 4, 7, 10};
        Arrays.fill(filled, 5);
        System.out.println("fill whole array  : " + Arrays.toString(filled));

        int[] partial = {2, 4, 7, 7, 7, 10};
        Arrays.fill(partial, 1, 5, 8);   // indices 1..4
        System.out.println("fill partial array: " + Arrays.toString(partial));

        int[] list = {2, 4, 7, 10};
        System.out.println("toString          : " + Arrays.toString(list));
    }
}
