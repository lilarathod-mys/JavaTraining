package com.bri8.topic3.operators;

// Session 3, Slide 5: Operator precedence
// Java evaluates *, /, % before + and -. Parentheses override precedence.
public class OperatorPrecedenceDemo {

    public static void main(String[] args) {
        System.out.println("3 + 4 * 2       = " + (3 + 4 * 2));       // 11
        System.out.println("(3 + 4) * 2     = " + ((3 + 4) * 2));     // 14
        System.out.println("10 - 8 / 4      = " + (10 - 8 / 4));      // 8
        System.out.println("10 % 4 + 2 * 3  = " + (10 % 4 + 2 * 3));  // 8
        System.out.println("(10 + 2) / 4    = " + ((10 + 2) / 4));    // 3
        System.out.println("2 + 3 * 4 - 6 / 2 = " + (2 + 3 * 4 - 6 / 2)); // 11
    }
}
