package com.bri8.topic3.operators;

// Session 3, Slides 11-12: Boolean data type and relational operators
public class BooleanDataTypeDemo {

    public static void main(String[] args) {
        boolean lightsOn = true;
        System.out.println("lightsOn = " + lightsOn);

        int a = 10;
        int b = 20;

        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));
        System.out.println("a >  b : " + (a > b));
        System.out.println("a <  b : " + (a < b));
        System.out.println("a >= b : " + (a >= b));
        System.out.println("a <= b : " + (a <= b));

        // true and false are reserved literals and cannot be identifiers.
        boolean finished = false;
        System.out.println("finished = " + finished);
    }
}
