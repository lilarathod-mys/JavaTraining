package com.bri8.topic1.InterfaceAbstractInnerClassExample;

// Abstract class: can have both abstract methods and normal methods.
// We cannot create an object of an abstract class directly.
public abstract class Employee {
    protected String name;

    public Employee(String name) {
        this.name = name;
    }

    // Abstract method (no body) - child class must implement it
    public abstract void showRole();

    // Normal (concrete) method - child class can use it directly
    public void showName() {
        System.out.println("Employee Name: " + name);
    }
}
