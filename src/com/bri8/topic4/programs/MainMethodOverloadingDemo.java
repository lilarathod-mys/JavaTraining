package com.bri8.topic4.programs;

// Session 4, Slide 9: Main method overloading
// Only main(String[] args) is used by the JVM as the entry point.
// The other overloads are normal methods that can be called explicitly.
public class MainMethodOverloadingDemo {

    public static void main(int[] args) {
        System.out.println("int");
    }

    public static void main(String[] args) {
        System.out.println("string");
        main(new int[]{});
        main(new float[]{});
    }

    public static void main(float[] args) {
        System.out.println("float");
    }
}
