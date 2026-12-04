package com.bri8.topic5.arrays.arrayalgorithms;

// Session 5, Slide 55: Finding the smallest index of the largest element
public class ArrayLargestIndexDemo {

    public static void main(String[] args) {
        double[] myList = {5.6, 4.5, 3.3, 13.2, 11123, 34.33, 34.0, 45.45, 99.993, 11123};

        double max = myList[0];
        int indexOfMax = 0;

        for (int i = 1; i < myList.length; i++) {
            if (myList[i] > max) {       // strict > keeps the FIRST largest index
                max = myList[i];
                indexOfMax = i;
            }
        }

        System.out.println("Largest element = " + max);
        System.out.println("First index of the largest element = " + indexOfMax);
    }
}
