package com.bri8.topic4.exceptions;

/**
 * Session 1, Slides 5-7, 10-11 and Session 2, Slide 2.
 *
 * A quick visual summary of the exception hierarchy:
 * checked vs. unchecked exceptions, and the Error branch.
 */
public class ExceptionHierarchyDemo {

    public static void main(String[] args) {
        System.out.println("=== Exception hierarchy ===");
        System.out.println("Throwable");
        System.out.println(" |-- Error  (UNCHECKED - irrecoverable)");
        System.out.println(" |     |-- OutOfMemoryError, VirtualMachineError, AssertionError");
        System.out.println(" |");
        System.out.println(" |-- Exception");
        System.out.println("       |-- RuntimeException  (UNCHECKED - logic bugs)");
        System.out.println("       |     |-- ArithmeticException, NullPointerException,");
        System.out.println("       |         ArrayIndexOutOfBoundsException, IllegalArgumentException");
        System.out.println("       |");
        System.out.println("       |-- Checked exceptions (compiler forces you to handle them)");
        System.out.println("             |-- IOException, SQLException, ClassNotFoundException");

        System.out.println();
        System.out.println("=== Classifying a few real objects ===");
        classify(new ArithmeticException("divide by zero"));
        classify(new NullPointerException("null reference"));
        classify(new java.io.IOException("file not found"));
        classify(new AssertionError("assertion failed"));
    }

    private static void classify(Throwable problem) {
        String kind;
        if (problem instanceof Error) {
            kind = "Error (unchecked) - normally not caught";
        } else if (problem instanceof RuntimeException) {
            kind = "Unchecked exception";
        } else if (problem instanceof Exception) {
            kind = "Checked exception";
        } else {
            kind = "Throwable";
        }
        System.out.printf("%-28s -> %s%n", problem.getClass().getSimpleName(), kind);
    }
}
