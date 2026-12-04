package com.bri8.topic5.arrays.forloops;

// Session 5, Slides 45-46: Short-circuit (lazy) evaluation
public class ShortCircuitEvaluationDemo {

    static boolean left() {
        System.out.println("  left() evaluated");
        return false;
    }

    static boolean right() {
        System.out.println("  right() evaluated");
        return true;
    }

    public static void main(String[] args) {
        System.out.println("Using && (short-circuit):");
        if (left() && right()) {
            System.out.println("Both true");
        }

        System.out.println("Using & (complete evaluation):");
        if (left() & right()) {
            System.out.println("Both true");
        }

        // Practical use: avoid division by zero.
        int number = 0;
        int sum = 100;
        if (number != 0 && sum / number > 5) {
            System.out.println("Condition is true");
        } else {
            System.out.println("Condition is false; no division by zero occurred");
        }
    }
}
