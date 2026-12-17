package com.bri8.topic1.InterfaceAbstractInnerClassExample;
class Outer {
    private String message = "Hello from Outer";

    class Inner {
        void display() {
            System.out.println(message);
        }
    }
}
