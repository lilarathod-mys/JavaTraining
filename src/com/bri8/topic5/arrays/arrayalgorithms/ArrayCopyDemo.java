package com.bri8.topic5.arrays.arrayalgorithms;

// Session 5, Slides 58-59: Copying arrays
import java.util.Arrays;

public class ArrayCopyDemo {

    public static void main(String[] args) {
        int[] sourceArray = {2, 3, 1, 5, 10};

        // 1. Copy element by element with a loop.
        int[] targetArray = new int[sourceArray.length];
        for (int i = 0; i < sourceArray.length; i++) {
            targetArray[i] = sourceArray[i];
        }
        System.out.println("Loop copy       : " + Arrays.toString(targetArray));

        // 2. Copy with System.arraycopy.
        int[] target2 = new int[sourceArray.length];
        System.arraycopy(sourceArray, 0, target2, 0, sourceArray.length);
        System.out.println("arraycopy()     : " + Arrays.toString(target2));

        // 3. Copy with clone().
        int[] target3 = sourceArray.clone();
        System.out.println("clone()         : " + Arrays.toString(target3));

        // Assignment copies only the reference, not the elements.
        int[] list1 = {1, 2, 3};
        int[] list2 = list1;
        list2[0] = 99;
        System.out.println("After list2 = list1, list1[0] = " + list1[0]
                + " (both variables point to the same array)");
    }
}
