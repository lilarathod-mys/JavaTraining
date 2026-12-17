package com.bri8.topic1.InterfaceAbstractInnerClassExample;

public class InnerClassDemo {
    public static void main(String[] args) {
        // Step 1: Create an instance of the outer class
        Outer outerObj = new Outer();

        // Step 2: Use the outer object to create the inner object
        Outer.Inner innerObj = outerObj.new Inner();

        // Step 3: Access inner class methods or fields
        innerObj.display();
    }
}
