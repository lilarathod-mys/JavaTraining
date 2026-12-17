package com.bri8.topic4.exceptions;

/**
 * Session 1, Slides 8 and 10: unchecked exceptions.
 *
 * RuntimeException, Error and their subclasses are unchecked: Java does not
 * force a try/catch, but these exceptions signal flaws in the program logic.
 */
public class UncheckedExceptionsDemo {

    public static void main(String[] args) {
        System.out.println("=== Unchecked exceptions (found at run time) ===");

        arithmeticException();
        nullPointerException();
        arrayIndexOutOfBoundsException();

        System.out.println();
        System.out.println("All three errors were handled, so this program finishes normally.");
    }

    private static void arithmeticException() {
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());
        }
    }

    private static void nullPointerException() {
        String name = null;
        try {
            System.out.println(name.length());  // accessing a null reference
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: " + e.getClass().getSimpleName());
        }
    }

    private static void arrayIndexOutOfBoundsException() {
        int[] numbers = new int[3];
        try {
            numbers[3] = 50;  // valid indexes are 0, 1 and 2
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: " + e.getMessage());
        }
    }
}
