package com.bri8.topic1.constructors;

/**
 * Demonstrates constructor chaining using this(...).
 */
public class ConstructorChainingDemo {
    private final String id;
    private final String name;
    private final String department;

    public ConstructorChainingDemo(String id) {
        this(id, "Unknown");
        System.out.println("1-arg constructor called");
    }

    public ConstructorChainingDemo(String id, String name) {
        this(id, name, "Training");
        System.out.println("2-arg constructor called");
    }

    public ConstructorChainingDemo(String id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
        System.out.println("3-arg constructor called");
    }

    public void print() {
        System.out.println("Employee[id=" + id + ", name=" + name + ", dept=" + department + "]");
    }

    public static void main(String[] args) {
        ConstructorChainingDemo emp = new ConstructorChainingDemo("E101");
        emp.print();
    }
}
