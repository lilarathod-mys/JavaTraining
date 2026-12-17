package com.bri8.topic4.exceptions;

/**
 * Session 3, Slides 2-4: declaring and throwing exceptions.
 *
 * "throw" creates and throws an exception object.
 * "throws" declares on a method that callers must handle it.
 */
public class ThrowThrowsDemo {

    public static void main(String[] args) {
        System.out.println("=== throw and throws ===");

        try {
            setAge(25);
            setAge(0);   // throws IllegalArgumentException
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            pause(5);    // checked exception declared with throws
            System.out.println("pause() finished.");
        } catch (InterruptedException e) {
            System.out.println("Caught InterruptedException.");
            Thread.currentThread().interrupt();
        }

        System.out.println("Program finished.");
    }

    /** Set a new age. Copied from the slide's setAge() example. */
    private static void setAge(int age) throws IllegalArgumentException {
        if (age > 0) {
            System.out.println("Age set to " + age);
        } else {
            throw new IllegalArgumentException("Age cannot be negative or zero");
        }
    }

    // A checked exception must be declared or handled by the caller.
    private static void pause(long milliseconds) throws InterruptedException {
        Thread.sleep(milliseconds);
    }
}
