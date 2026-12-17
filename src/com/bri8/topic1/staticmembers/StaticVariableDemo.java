package com.bri8.topic1.staticmembers;

/**
 * Demonstrates static variables: one copy shared by all objects.
 */
public class StaticVariableDemo {
    static String institute = "BRi8 Consultancy"; // shared (class-level)
    String traineeName; // instance-level

    public StaticVariableDemo(String traineeName) {
        this.traineeName = traineeName;
    }

    public void show() {
        System.out.println(traineeName + " - " + institute);
    }

    public static void main(String[] args) {
        StaticVariableDemo t1 = new StaticVariableDemo("Neha");
        StaticVariableDemo t2 = new StaticVariableDemo("Arjun");

        t1.show();
        t2.show();

        // Changing static variable affects all objects.
        StaticVariableDemo.institute = "BRi8 Consultancy - Java Training";
        System.out.println("After changing static variable:");
        t1.show();
        t2.show();
    }
}
