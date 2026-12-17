package com.bri8.topic1.constructors;

/**
 * Demonstrates the default/no-arg constructor behavior.
 * When no constructor is written, Java provides a default one.
 */
public class DefaultConstructorDemo {
    String name;
    int value;

    public static void main(String[] args) {
        DefaultConstructorDemo obj = new DefaultConstructorDemo();
        System.out.println("name = " + obj.name);   // null (default for reference types)
        System.out.println("value = " + obj.value); // 0 (default for int)
        System.out.println("Default constructor created the object with default field values.");
    }
}
