package com.bri8.topic4.exceptions;

/**
 * Session 2, Slide 7: nested try blocks.
 *
 * Each inner try has its own catch. An exception that no inner catch handles
 * travels outward to the outer catch.
 */
public class NestedTryBlockDemo {

    public static void main(String[] args) {
        System.out.println("=== Nested try blocks ===");

        try {
            try {
                int b = 39 / 0;
                System.out.println(b);
            } catch (ArithmeticException e) {
                System.out.println("Inner catch (arithmetic): " + e);
            }

            try {
                int[] numbers = new int[10];
                numbers[10] = 50;  // out of bounds
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Inner catch (array): " + e);
            }

            System.out.println("other statement");
        } catch (Exception e) {
            System.out.println("handled the exception (outer catch)");
        }

        System.out.println("normal flow..");
    }
}
