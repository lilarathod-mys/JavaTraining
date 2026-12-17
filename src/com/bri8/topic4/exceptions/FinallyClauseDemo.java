package com.bri8.topic4.exceptions;

/**
 * Session 3, Slide 6: the finally clause.
 *
 * finally runs whether the try block succeeds, throws an exception, or even
 * returns from the catch block. It is the right place for cleanup code.
 */
public class FinallyClauseDemo {

    public static void main(String[] args) {
        System.out.println("=== The finally clause ===");

        System.out.println("-- case 1: no exception --");
        demonstrate(false);

        System.out.println();
        System.out.println("-- case 2: exception is caught, then return --");
        demonstrate(true);

        System.out.println();
        System.out.println("Back in main after both cases.");
    }

    private static void demonstrate(boolean fail) {
        try {
            System.out.println("try block");
            if (fail) {
                throw new ArithmeticException("boom");
            }
        } catch (ArithmeticException e) {
            System.out.println("catch: " + e.getMessage());
            return;  // finally still runs before the method returns
        } finally {
            System.out.println("finally: always executes");
        }
        System.out.println("after finally (only reached when there is no return)");
    }
}
