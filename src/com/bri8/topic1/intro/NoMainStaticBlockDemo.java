package com.bri8.topic1.intro;

// Session 1, Slide 2 (speaker notes): a class with no main() method.
// This file COMPILES successfully, but running it produces:
// Error: Main method not found in class NoMainStaticBlockDemo, ...
// The static block is the first thing the JVM executes, but the JVM
// still needs public static void main(String[] args) to start the program.
public class NoMainStaticBlockDemo {

    static {
        System.out.println("Static block");
    }
}
