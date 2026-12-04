package com.bri8.topic2.oop;

// Session 2, Slides 5-7: Abstraction
// Abstraction hides implementation details behind a simple interface.
// Java supports it with abstract classes and interfaces.
public class AbstractionDemo {

    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);

        circle.describe();
        rectangle.describe();
    }
}

// Abstract class: cannot be instantiated; defines a common contract.
abstract class Shape {

    abstract double area();

    // Non-abstract method shared by all subclasses.
    void describe() {
        System.out.printf("%s has area %.2f%n", getClass().getSimpleName(), area());
    }
}

class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private final double length;
    private final double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}
