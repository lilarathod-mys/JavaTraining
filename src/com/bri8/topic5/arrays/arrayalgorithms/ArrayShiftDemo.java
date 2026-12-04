package com.bri8.topic5.arrays.arrayalgorithms;

// Session 5, Slide 56: Shifting elements (left rotation by one position)
public class ArrayShiftDemo {

    public static void main(String[] args) {
        double[] myList = {1, 2, 3, 4, 5};

        double temp = myList[0];
        for (int i = 1; i < myList.length; i++) {
            myList[i - 1] = myList[i];
        }
        myList[myList.length - 1] = temp;

        System.out.print("After left shift: ");
        for (double value : myList) {
            System.out.print((int) value + " ");
        }
        System.out.println();
    }
}
