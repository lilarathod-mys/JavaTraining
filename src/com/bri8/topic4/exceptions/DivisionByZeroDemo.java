package com.bri8.topic4.exceptions;

/**
 * Session 1, Slide 4: "Example of Run Time Error / Exception".
 *
 * The slide shows a division by zero that crashes the program because nobody
 * handles the ArithmeticException. The same code is kept below, but the call
 * is wrapped in a try/catch so that this demo can finish and explain what
 * would otherwise happen.
 */
public class DivisionByZeroDemo {

    public static void main(String[] args) {
        System.out.println("=== Division by zero (an unhandled runtime error) ===");

        // This is the exact calculation from the slide.
        try {
            runSlideCode();
        } catch (ArithmeticException e) {
            System.out.println("Without a handler the JVM would crash here:");
            System.out.println("  " + e);
        }

        System.out.println();
        System.out.println("With a handler the program reaches a known state and continues.");
    }

    private static void runSlideCode() {
        int a = 10;
        int b = 5;
        int c = 5;

        int x = a / (b + c);
        System.out.println("x = " + x);

        int y = a / (b - c);  // Error: division by zero (b - c == 0)
        System.out.println("y = " + y);  // never reached
    }
}
