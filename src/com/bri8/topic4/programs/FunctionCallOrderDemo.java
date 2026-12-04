package com.bri8.topic4.programs;

// Session 4, Slide 7: Call a method before its definition.
// Java does not require methods to be declared before they are used.
public class FunctionCallOrderDemo {

    public static void main(String[] args) {
        CallOrder object = new CallOrder();
        object.show();
    }
}

class CallOrder {

    void show() {
        disp();                                  // disp() is defined later
        System.out.println("i am show function");
    }

    void disp() {
        System.out.println("i am disp function");
    }
}
