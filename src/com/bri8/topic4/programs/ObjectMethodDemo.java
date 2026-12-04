package com.bri8.topic4.programs;

// Session 4, Slide 2: Create an object and call a method through it.
// Expected output: hello world!
public class ObjectMethodDemo {

    public static void main(String[] args) {
        FirstObjectDemo first = new FirstObjectDemo();
        first.show();
    }
}

class FirstObjectDemo {

    void show() {
        System.out.println("hello world!");
    }
}
