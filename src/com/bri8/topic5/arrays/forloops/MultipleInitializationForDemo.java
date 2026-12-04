package com.bri8.topic5.arrays.forloops;

// Session 5, Slide 38: Multiple initialization and update actions in a for loop
public class MultipleInitializationForDemo {

    public static void main(String[] args) {
        // Compute 9! (factorial) using multiple initializations.
        int product;
        for (int n = 1, p = 1; n < 10; n++) {
            p = p * n;
            product = p;
            if (n == 9) {
                System.out.println("9! = " + product);
            }
        }

        // Multiple update actions
        for (int n = 1, p = 100; n < p; n++, p -= n) {
            System.out.println("n = " + n + ", p = " + p);
            if (n == 3) {
                break;                 // keep the output short
            }
        }
    }
}
