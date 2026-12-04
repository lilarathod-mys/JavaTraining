package com.bri8.topic5.arrays.conditions;

// Session 5, Slide 7: Boolean expressions and relational operators
public class BooleanExpressionsDemo {

    public static void main(String[] args) {
        int count = 2;
        int n = 5;
        double balance = 500;
        double min = 1000;

        System.out.println("count < n        : " + (count < n));       // true
        System.out.println("balance <= min   : " + (balance <= min)); // true

        System.out.println("10 == 10         : " + (10 == 10));
        System.out.println("10 != 10         : " + (10 != 10));
        System.out.println("10 >  5          : " + (10 > 5));
        System.out.println("10 >= 10         : " + (10 >= 10));
    }
}
