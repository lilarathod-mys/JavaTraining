package com.bri8.topic4.programs;

// Session 4, Slide 11: A local variable cannot be static, public, private
// or protected. The original slide contains compile errors; the invalid
// declarations are kept as comments so the file compiles and runs.
public class LocalVariableModifiersDemo {

    public static void main(String[] args) {
        LocalVariables first = new LocalVariables();
        first.show();
    }
}

class LocalVariables {

    void show() {
        // static int a = 5;     // compile error: static not allowed here
        // public int b = 6;     // compile error: access modifier not allowed here
        int a = 5;               // valid local variables
        int b = 6;

        System.out.println(a);
        System.out.println(b);
    }
}
