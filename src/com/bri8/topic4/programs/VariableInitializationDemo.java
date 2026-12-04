package com.bri8.topic4.programs;

// Session 4, Slide 3: Declare and initialize variables of different types.
public class VariableInitializationDemo {

    public static void main(String[] args) {
        DemoValues values = new DemoValues();
        values.show();
    }
}

class DemoValues {

    void show() {
        int a = 10, x = 12;
        float b = 4567.393f;      // f suffix is required for a float literal
        double c = 123.45;

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(a + x);
        System.out.println("the addition value is " + (a + x));
    }
}
