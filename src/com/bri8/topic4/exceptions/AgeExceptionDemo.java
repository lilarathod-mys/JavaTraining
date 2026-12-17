package com.bri8.topic4.exceptions;

/**
 * Session 3, Slides 7-8: defining a custom exception class.
 *
 * AgeException extends ArithmeticException (an existing unchecked exception).
 * The slide assigns its "message" field before calling super(); Java requires
 * super() to be the first statement, so getMessage() is used in toString().
 */
public class AgeExceptionDemo {

    public static void main(String[] args) {
        System.out.println("=== Custom exception: AgeException ===");

        try {
            validateAge(20);
            validateAge(0);
        } catch (AgeException e) {
            System.out.println("Caught custom exception: " + e);
        }

        System.out.println("Program continues.");
    }

    private static void validateAge(int age) {
        if (age <= 0) {
            throw new AgeException();
        }
        System.out.println("Valid age: " + age);
    }
}

class AgeException extends ArithmeticException {

    AgeException() {
        super("Age is less than or equal to 0");
    }

    AgeException(String message) {
        super(message);
    }

    @Override
    public String toString() {
        return getMessage();
    }
}
