package com.bri8.topic1.staticmembers;

/**
 * Demonstrates static methods: called using the class name, no object needed.
 */
public class StaticMethodDemo {

    public static int add(int a, int b) {
        return a + b;
    }

    public static int square(int n) {
        return n * n;
    }

    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    public static void main(String[] args) {
        System.out.println("add(10, 20) = " + StaticMethodDemo.add(10, 20));
        System.out.println("square(7) = " + StaticMethodDemo.square(7));
        System.out.println("isEven(14) = " + StaticMethodDemo.isEven(14));
        System.out.println("isEven(9) = " + StaticMethodDemo.isEven(9));
    }
}
