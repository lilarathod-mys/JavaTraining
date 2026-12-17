package com.bri8.topic1.constructors;

/**
 * Demonstrates constructor overloading: same name, different parameter lists.
 */
public class ConstructorOverloadingDemo {
    private final String course;
    private final int durationWeeks;
    private final String mode;

    public ConstructorOverloadingDemo() {
        this("Java Basics", 4, "Offline");
    }

    public ConstructorOverloadingDemo(String course, int durationWeeks) {
        this(course, durationWeeks, "Offline");
    }

    public ConstructorOverloadingDemo(String course, int durationWeeks, String mode) {
        this.course = course;
        this.durationWeeks = durationWeeks;
        this.mode = mode;
    }

    public void show() {
        System.out.println(course + " | " + durationWeeks + " weeks | " + mode);
    }

    public static void main(String[] args) {
        new ConstructorOverloadingDemo().show();
        new ConstructorOverloadingDemo("Spring Boot", 6).show();
        new ConstructorOverloadingDemo("Java Backend", 12, "Online").show();
    }
}
