package com.bri8.topic5.arrays.arrayalgorithms;

// Session 5, Slide 56: Random shuffling
public class ArrayShuffleDemo {

    public static void main(String[] args) {
        double[] myList = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        for (int i = myList.length - 1; i > 0; i--) {
            int j = (int) (Math.random() * (i + 1));
            double temp = myList[i];
            myList[i] = myList[j];
            myList[j] = temp;
        }

        System.out.print("Shuffled array: ");
        for (double value : myList) {
            System.out.print((int) value + " ");
        }
        System.out.println();
    }
}
