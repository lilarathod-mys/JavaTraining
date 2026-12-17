package com.bri8.topic1.InterfaceAbstractInnerClassExample;

// Developer is a normal class.
// It extends abstract class Employee and implements interface Workable.
public class Developer extends Employee implements Workable {

    public Developer(String name) {
        super(name); // call parent (Employee) constructor
    }

    @Override
    public void showRole() {
        System.out.println("Role: Software Developer");
    }

    @Override
    public void work() {
        System.out.println(name + " is writing Java code.");
    }

    // Inner class: a class defined inside another class.
    // It can access members of the outer class (like name).
    public class Laptop {
        private String brand;

        public Laptop(String brand) {
            this.brand = brand;
        }

        public void showLaptopDetails() {
            System.out.println(name + " is using a " + brand + " laptop.");
        }
    }
}
