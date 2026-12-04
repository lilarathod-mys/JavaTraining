package com.bri8.topic4.programs;

// Session 4, Slide 5: Default values with different access modifiers
// and static/non-static fields.
public class AccessModifierDefaultsDemo {

    public static void main(String[] args) {
        AccessModifierFields first = new AccessModifierFields();
        first.show();
    }
}

class AccessModifierFields {

    int a1;
    public int a2;
    private int a3;
    protected int a4;
    static int a5;
    public static int a6;
    private static int a7;
    protected static int a8;

    void show() {
        System.out.println("value of a1 is " + a1);
        System.out.println(a1 + "," + a2 + "," + a3);
        System.out.println(a4 + "," + a5 + "," + a6 + "," + a7 + "," + a8);
    }
}
