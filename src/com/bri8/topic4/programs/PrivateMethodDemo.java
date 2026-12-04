package com.bri8.topic4.programs;

// Session 4, Slide 12: Private method accessed through a public method.
public class PrivateMethodDemo {

    public static void main(String[] args) {
        PrivateMethod object = new PrivateMethod();
        System.out.println("main:" + object.callPrivate());
    }
}

class PrivateMethod {

    private int a = 10;

    private String method() {
        System.out.println("I am private");
        return "hai";
    }

    String callPrivate() {
        return method();         // allowed: same class
    }
}
