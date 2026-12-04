package com.bri8.topic5.arrays.arraybasics;

// Session 5, Slide 52: Initializing an array with random values
public class ArrayRandomValuesDemo {

    public static void main(String[] args) {
        double[] myList = new double[10];

        for (int i = 0; i < myList.length; i++) {
            myList[i] = Math.random() * 100;   // 0.0 <= value < 100.0
        }

        for (int i = 0; i < myList.length; i++) {
            System.out.printf("myList[%d] = %.2f%n", i, myList[i]);
        }
    }
}
