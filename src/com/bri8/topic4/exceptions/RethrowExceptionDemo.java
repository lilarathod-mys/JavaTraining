package com.bri8.topic4.exceptions;

/**
 * Session 3, Slide 5: rethrowing an exception.
 *
 * A catch block can do some work (for example, logging) and then pass the
 * same exception on to the caller with "throw ex;".
 */
public class RethrowExceptionDemo {

    public static void main(String[] args) {
        System.out.println("=== Rethrowing an exception ===");

        try {
            handleAndRethrow();
        } catch (IllegalStateException ex) {
            System.out.println("Caught at top level: " + ex.getMessage());
        }

        System.out.println("Program continues after the rethrow.");
    }

    private static void riskyOperation() {
        throw new IllegalStateException("something went wrong");
    }

    private static void handleAndRethrow() {
        try {
            riskyOperation();
        } catch (IllegalStateException ex) {
            System.out.println("Handling before exit: logging '" + ex.getMessage() + "'");
            throw ex;  // rethrow the same exception object
        }
    }
}
