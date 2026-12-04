package com.bri8.topic4.programs;

// Session 4, Slide 6: Scope of access modifiers.
// The original slide tries to read private fields from another class, which
// does NOT compile. The illegal lines are shown as comments below and a
// public getter is used instead.
public class AccessModifierScopeDemo {

    public static void main(String[] args) {
        ScopeFields first = new ScopeFields();

        System.out.println(first.a1);       // default  - same package
        System.out.println(first.a2);       // public   - anywhere
        // System.out.println(first.a3);    // private  - compile error
        System.out.println(first.a4);       // protected - same package
        System.out.println(first.a5);       // static default
        // System.out.println(first.a7);    // private static - compile error
        System.out.println(first.getA3());

        System.out.println(first.a6);
        System.out.println(first.a8);
    }
}

class ScopeFields {
    int a1 = 1;
    public int a2 = 2;
    private int a3 = 3;
    protected int a4 = 4;
    static int a5 = 5;
    public static int a6 = 6;
    private static int a7 = 7;
    protected static int a8 = 8;

    public int getA3() {
        return a3;
    }

    public static int getA7() {
        return a7;
    }
}
