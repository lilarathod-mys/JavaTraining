package com.bri8.topic5.arrays.whileloops;

// Session 5, Slide 44: Empty while statement
// The semicolon after while (...) creates an empty loop body. Because number
// never changes inside that empty body, the loop never ends. The buggy block
// is commented out; the corrected version runs.
public class EmptyWhileStatementDemo {

    public static void main(String[] args) {
        /*
        int product = 1, number = 1;
        while (number <= 10);       // <-- infinite loop!
        {
            product = product * number;
            number++;
        }
        System.out.println(product);
        */

        int product = 1, number = 1;
        while (number <= 10) {
            product = product * number;
            number++;
        }
        System.out.println("Corrected product = " + product);
    }
}
