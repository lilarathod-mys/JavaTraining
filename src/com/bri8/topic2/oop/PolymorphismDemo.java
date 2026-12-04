package com.bri8.topic2.oop;

// Session 2, Slides 15-19: Polymorphism
// 1. Method overloading  -> same method name, different parameter lists (compile time)
// 2. Method overriding   -> child class replaces a parent method (run time)
public class PolymorphismDemo {

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        System.out.println("add(int, int)      = " + calculator.add(10, 20));
        System.out.println("add(double, double)= " + calculator.add(2.5, 4.5));

        PolyAnimal animal = new PolyDog();   // parent reference -> child object
        animal.sound();

        animal = new PolyCat();
        animal.sound();
    }
}

class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }
}

class PolyAnimal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class PolyDog extends PolyAnimal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class PolyCat extends PolyAnimal {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}
