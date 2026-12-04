package com.bri8.topic5.arrays.arrayalgorithms;

// Session 5, Slide 54: Finding the largest element
public class ArrayLargestElementDemo {

    public static void main(String[] args) {
        double[] myList = {5.6, 4.5, 3.3, 13.2, 4.0, 34.33, 34.0, 45.45, 99.993, 11123};

        double max = myList[0];
        for (int i = 1; i < myList.length; i++) {
            if (myList[i] > max) {
                max = myList[i];
            }
        }

        System.out.println("Largest element = " + max);
    }
}
