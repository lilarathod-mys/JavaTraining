package com.bri8.topic3.operators;

// Session 3, Slides 9-10: Numeric type conversion / casting
// Widening (small -> large) is automatic.
// Narrowing (large -> small) must be done explicitly with a cast.
public class NumericTypeConversionDemo {

    public static void main(String[] args) {
        // Explicit narrowing: the fractional part is truncated.
        System.out.println((int) 1.7);          // 1

        // 1 is widened to 1.0 before the division.
        System.out.println((double) 1 / 2);     // 0.5

        // Both operands are int, so integer division is used.
        System.out.println(1 / 2);              // 0

        // Automatic widening.
        int wholeNumber = 25;
        double widened = wholeNumber;
        System.out.println("widened int -> double : " + widened);

        // Explicit narrowing.
        double decimalNumber = 25.99;
        int narrowed = (int) decimalNumber;
        System.out.println("narrowed double -> int: " + narrowed);

        // A cast can overflow when the value does not fit the target type.
        byte small = (byte) 130;
        System.out.println("(byte) 130 (overflow) : " + small);
    }
}
