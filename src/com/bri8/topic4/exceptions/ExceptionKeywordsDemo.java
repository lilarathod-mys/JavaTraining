package com.bri8.topic4.exceptions;

/**
 * Session 1, Slide 9: the five keywords of exception handling.
 *
 * try     - code that might fail
 * catch   - the handler that runs when a matching exception is thrown
 * throw   - creates and throws an exception object
 * throws  - declares the exceptions a method may pass to its caller
 * finally - code that always runs, exception or no exception
 */
public class ExceptionKeywordsDemo {

    public static void main(String[] args) {
        System.out.println("=== The five exception-handling keywords ===");

        try {
            checkAge(-5);          // throw happens inside checkAge()
        } catch (IllegalArgumentException e) {
            System.out.println("catch: " + e.getMessage());
        } finally {
            System.out.println("finally: this block always executes.");
        }

        System.out.println("Program continues after try/catch/finally.");
    }

    // "throws" tells the caller that this method may pass on this exception.
    private static void checkAge(int age) throws IllegalArgumentException {
        if (age > 0) {
            System.out.println("Age accepted: " + age);
        } else {
            throw new IllegalArgumentException("Age cannot be negative or zero");
        }
    }
}
