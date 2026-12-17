package com.bri8.topic1.staticmembers;

/**
 * Combines constructor + static variable + static method.
 * Static counter tracks how many objects were created.
 */
public class StaticCounterDemo {
    private static int count = 0; // shared across all instances

    private final int id;
    private final String name;

    public StaticCounterDemo(String name) {
        this.name = name;
        this.id = ++count; // increments the shared counter
    }

    public static int getCount() {
        return count;
    }

    public void show() {
        System.out.println("ID=" + id + ", Name=" + name);
    }

    public static void main(String[] args) {
        StaticCounterDemo a = new StaticCounterDemo("Laptop");
        StaticCounterDemo b = new StaticCounterDemo("Keyboard");
        StaticCounterDemo c = new StaticCounterDemo("Mouse");

        a.show();
        b.show();
        c.show();

        System.out.println("Total objects created: " + StaticCounterDemo.getCount());
    }
}
