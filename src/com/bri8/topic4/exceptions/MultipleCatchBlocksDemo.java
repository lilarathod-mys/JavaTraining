package com.bri8.topic4.exceptions;

/**
 * Session 2, Slide 8: multiple catch blocks after one try block.
 *
 * Specific handlers must appear before the general Exception handler,
 * otherwise the general one would catch everything first.
 */
public class MultipleCatchBlocksDemo {

    public static void main(String[] args) {
        System.out.println("=== Multiple catch blocks ===");

        runCase("array");
        runCase("number");
        runCase("safe");
    }

    private static void runCase(String kind) {
        System.out.println("-- case: " + kind + " --");
        try {
            switch (kind) {
                case "array" -> {
                    int[] values = new int[2];
                    values[2] = 9;  // ArrayIndexOutOfBoundsException
                }
                case "number" -> Integer.parseInt("abc");  // NumberFormatException
                default -> System.out.println("No exception: normal flow.");
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Caught NumberFormatException: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Caught generic Exception: " + e.getMessage());
        }
    }
}
