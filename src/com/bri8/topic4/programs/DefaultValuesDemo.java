package com.bri8.topic4.programs;

// Session 4, Slide 4: Default initial values of instance fields.
// Numeric primitives -> 0, char -> '\u0000', object references -> null.
public class DefaultValuesDemo {

    public static void main(String[] args) {
        DefaultValues values = new DefaultValues();
        values.show();
    }
}

class DefaultValues {

    int k;
    float f1;
    char c1;
    String s1;

    void show() {
        System.out.println("int    k  = " + k);
        System.out.println("float  f1 = " + f1);
        System.out.println("char   c1 = '" + c1 + "' (Unicode " + (int) c1 + ")");
        System.out.println("String s1 = " + s1);
    }
}
