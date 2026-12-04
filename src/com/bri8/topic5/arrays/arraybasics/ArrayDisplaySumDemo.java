package com.bri8.topic5.arrays.arraybasics;

// Session 5, Slide 53: Displaying the array and summing all elements
public class ArrayDisplaySumDemo {

    public static void main(String[] args) {
        double[] myList = {5.6, 4.5, 3.3, 13.2, 4.0, 34.33, 34.0, 45.45, 99.993, 11123};

        System.out.print("Array: ");
        for (int i = 0; i < myList.length; i++) {
            System.out.print(myList[i] + " ");
        }
        System.out.println();

        double total = 0;
        for (int i = 0; i < myList.length; i++) {
            total += myList[i];
        }
        System.out.println("Sum of all elements = " + total);
    }
}
