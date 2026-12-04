package com.bri8.topic5.arrays.arraybasics;

// Session 5, Slide 51: Accessing array elements through an index
import java.util.Arrays;

public class ArrayAccessDemo {

    public static void main(String[] args) {
        double[] myList = new double[10];

        // Assign 0 to myList[0], 1 to myList[1], ..., 9 to myList[9].
        for (int i = 0; i < myList.length; i++) {
            myList[i] = i;
        }

        myList[0] = 5.6;
        myList[1] = 4.5;
        myList[2] = myList[0] + myList[1];

        System.out.println("myList[0] = " + myList[0]);
        System.out.println("myList[1] = " + myList[1]);
        System.out.println("myList[2] = " + myList[2]);
        System.out.println("Last index = " + (myList.length - 1));
        System.out.println("myList[9]  = " + myList[9]);
        System.out.println(Arrays.toString(myList));
    }
}
