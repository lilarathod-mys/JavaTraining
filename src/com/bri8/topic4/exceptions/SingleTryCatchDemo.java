package com.bri8.topic4.exceptions;

/**
 * Session 2, Slide 6: a single try and catch block.
 *
 * The slide contains two typos ("ArithmaticException" and "System.out.printon").
 * Both are corrected here so the example compiles and runs as intended.
 */
public class SingleTryCatchDemo {

    public static void main(String[] args) {
        System.out.println("=== One try block, one catch block ===");

        int a = 10;
        int b = 5;
        int c = 5;

        try {
            int x = a / (b + c);
            System.out.println("x = " + x);

            int y = a / (b - c);  // division by zero
            System.out.println("y = " + y);  // not reached
        } catch (ArithmeticException e) {
            System.out.println("Caught arithmetic error: " + e);
        }

        System.out.println("Statement after the try/catch is still executed.");
    }
}
