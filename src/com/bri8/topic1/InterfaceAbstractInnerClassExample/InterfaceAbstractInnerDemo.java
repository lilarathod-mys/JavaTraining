package com.bri8.topic1.InterfaceAbstractInnerClassExample;

// Main class to run the example.
public class InterfaceAbstractInnerDemo {
    public static void main(String[] args) {
        System.out.println("=== Interface, Abstract Class and Inner Class Example ===");
        System.out.println();

        // We create object of Developer (child class).
        // We cannot create object of abstract class Employee directly.
        Developer dev = new Developer("Asha");

        // Methods from abstract class Employee
        dev.showName();
        dev.showRole();

        // Method from interface Workable
        dev.work();

        System.out.println();

        // Creating and using Inner class object
        // Inner class object is created using outer class object (dev).
        Developer.Laptop laptop = dev.new Laptop("Dell");
        laptop.showLaptopDetails();

        System.out.println();
        System.out.println("Interface: Workable (work method)");
        System.out.println("Abstract class: Employee (showRole abstract + showName normal)");
        System.out.println("Inner class: Laptop (inside Developer class)");
    }
}
