
package com.bri8.topic3.operators;

// Session 3, Slide 3: DisplayTime.java
// Reads a number of seconds and converts it to minutes + remaining seconds
// using the / (division) and % (remainder) operators.
import java.util.Scanner;

public class DisplayTime {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer for seconds: ");
        int seconds = input.nextInt();

        int minutes = seconds / 60;// (returns the quotient) 
        int remainingSeconds = seconds % 60;//returns the remainder after division

        System.out.println(seconds + " seconds is " + minutes
                + " minutes and " + remainingSeconds + " seconds");

        input.close();
    }
}
