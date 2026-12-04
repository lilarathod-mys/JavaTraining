package com.bri8.topic5.arrays.arraybasics;

// Session 5, Slide 52: Initializing an array with user input
import java.util.Scanner;

public class ArrayInputDemo {

    public static void main(String[] args) {
        double[] myList = new double[5];
        Scanner input = new Scanner(System.in);

        System.out.print("Enter " + myList.length + " values: ");
        for (int i = 0; i < myList.length; i++) {
            myList[i] = input.nextDouble();
        }

        System.out.println("You entered:");
        for (int i = 0; i < myList.length; i++) {
            System.out.println(myList[i]);
        }

        input.close();
    }
}
