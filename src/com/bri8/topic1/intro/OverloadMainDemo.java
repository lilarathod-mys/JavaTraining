package com.bri8.topic1.intro;

// Session 1, Slide 2 (speaker notes): overloading the main() method.
// Expected output:
// main method invoked
// 6
public class OverloadMainDemo {

    // Overloaded main method: different parameter list.
    public static void main(int a) {
        System.out.println(a);
    }

    // Entry point used by the JVM.
    public static void main(String[] args) {
        System.out.println("main method invoked");
        main(6);
    }
}
