package com.bri8.topic4.exceptions;

/**
 * Session 4, Slide 11: the simplest possible custom exception.
 *
 * The slide's MyCustomException has an empty body; a short message is added
 * here so that getMessage() prints something useful.
 */
public class MyCustomExceptionDemo {

    public static void main(String[] args) {
        System.out.println("=== Custom exception: MyCustomException ===");

        try {
            throw new MyCustomException();
        } catch (MyCustomException ex) {
            System.out.println("Caught the exception");
            System.out.println("Message: " + ex.getMessage());
        }

        System.out.println("rest of the code...");
    }
}

class MyCustomException extends Exception {

    MyCustomException() {
        super("Something went wrong in the custom code.");
    }
}
