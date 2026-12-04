package com.bri8.topic5.arrays.forloops;

// Session 5, Slide 43: Empty for statement
// The semicolon after the for header makes the loop body empty.
// The slide says the output is 1, but Java actually prints 11:
// the loop ends with number == 11, then product = 1 * 11.
public class EmptyForStatementDemo {

    public static void main(String[] args) {
        int product = 1, number;

        for (number = 1; number <= 10; number++) {
            // empty body
        }

        product = product * number;
        System.out.println("After the empty for loop, number = " + number);
        System.out.println("product = " + product);
    }
}
