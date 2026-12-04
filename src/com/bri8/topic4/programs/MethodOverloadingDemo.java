package com.bri8.topic4.programs;

// Session 4, Slide 8: Method (function) overloading
// Same method name, different parameter lists.
public class MethodOverloadingDemo {

    public static void main(String[] args) {
        OverloadTest test = new OverloadTest();

        test.show();
        test.show(5);
        test.show('a');
        test.show(5, 6);
        test.show(10, 'A');
    }
}

class OverloadTest {

    void show() {
        System.out.println("i am show fun in test class");
    }

    void show(char a) {
        System.out.println(a);
    }

    void show(int a) {
        System.out.println(a);
    }

    void show(int a, int b) {
        System.out.println(a + b + " abc");
    }

    void show(int a, char b) {
        System.out.println(a + b + " abc");   // int + char -> int
    }
}
