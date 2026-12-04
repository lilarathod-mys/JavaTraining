package com.bri8.topic5.arrays.arraymethods;

// Session 5, Slide 67: The java.util.Arrays class - sorting
import java.util.Arrays;

public class ArraysClassDemo {

    public static void main(String[] args) {
        double[] numbers = {6.0, 4.4, 1.9, 2.9, 3.4, 3.5};
        System.out.println("Before sort: " + Arrays.toString(numbers));
        Arrays.sort(numbers);
        System.out.println("After sort : " + Arrays.toString(numbers));

        double[] moreNumbers = {6.0, 4.4, 1.9, 2.9, 3.4, 3.5};
        Arrays.parallelSort(moreNumbers);
        System.out.println("parallelSort: " + Arrays.toString(moreNumbers));

        char[] chars = {'a', 'A', '4', 'F', 'D', 'P'};
        System.out.println("Before partial sort: " + Arrays.toString(chars));
        Arrays.sort(chars, 1, 3);       // sorts chars[1] and chars[2] only
        System.out.println("After partial sort : " + Arrays.toString(chars));
    }
}
