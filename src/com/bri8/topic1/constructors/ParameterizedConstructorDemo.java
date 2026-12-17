package com.bri8.topic1.constructors;

/**
 * Demonstrates a parameterized constructor.
 */
public class ParameterizedConstructorDemo {
    private final String studentName;
    private final int rollNo;

    public ParameterizedConstructorDemo(String studentName, int rollNo) {
        this.studentName = studentName;
        this.rollNo = rollNo;
    }

    public void display() {
        System.out.println("Student: " + studentName + ", Roll No: " + rollNo);
    }

    public static void main(String[] args) {
        ParameterizedConstructorDemo s1 = new ParameterizedConstructorDemo("Asha", 101);
        ParameterizedConstructorDemo s2 = new ParameterizedConstructorDemo("Ravi", 102);
        s1.display();
        s2.display();
    }
}
