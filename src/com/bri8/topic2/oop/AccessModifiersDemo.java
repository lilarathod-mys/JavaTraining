package com.bri8.topic2.oop;

// Session 2, Slides 24-25: Access Modifiers
// public    -> accessible from anywhere
// private   -> accessible only inside the same class
// protected -> same package + subclasses in other packages
// default   -> same package only (no modifier)
public class AccessModifiersDemo {

    public static void main(String[] args) {
        DemoObject object = new DemoObject();

        System.out.println("public value    : " + object.publicValue);
        System.out.println("protected value : " + object.protectedValue);
        System.out.println("default value   : " + object.defaultValue);

        // System.out.println(object.privateValue); // compile error: private
        System.out.println("private value   : " + object.getPrivateValue());
    }
}

class DemoObject {
    public int publicValue = 10;
    protected int protectedValue = 20;
    int defaultValue = 30;
    private int privateValue = 40;

    public int getPrivateValue() {  // controlled access to private data
        return privateValue;
    }
}
