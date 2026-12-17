package com.bri8.topic4.exceptions;

/**
 * Session 4, Slides 9-10: a checked custom exception for a business rule.
 *
 * InvalidAgeException extends Exception, so validate() must declare it and
 * main() must catch it.
 */
public class InvalidAgeExceptionDemo {

    public static void main(String[] args) {
        System.out.println("=== Custom exception: InvalidAgeException ===");

        try {
            validate(13);
        } catch (InvalidAgeException ex) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + ex);
        }

        System.out.println("rest of the code...");
    }

    private static void validate(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("age is not valid to vote");
        }
        System.out.println("welcome to vote");
    }
}

class InvalidAgeException extends Exception {

    InvalidAgeException(String message) {
        super(message);
    }
}
