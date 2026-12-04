package com.bri8.topic3.operators;

// Session 3, Slide 7: Increment (++) and decrement (--) operators
public class IncrementDecrementDemo {

    public static void main(String[] args) {
        int a = 5;

        System.out.println("a       = " + a);
        System.out.println("a++     = " + (a++));   // prints 5, then a becomes 6
        System.out.println("a       = " + a);

        System.out.println("++a     = " + (++a));   // a becomes 7, then prints 7
        System.out.println("a       = " + a);

        System.out.println("a--     = " + (a--));   // prints 7, then a becomes 6
        System.out.println("a       = " + a);

        System.out.println("--a     = " + (--a));   // a becomes 5, then prints 5
    }
}
