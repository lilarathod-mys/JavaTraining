package com.bri8.topic2.oop;

// Session 2, Slides 20-21: Abstract Classes
// An abstract class cannot be instantiated. It may contain abstract methods
// (no body) and non-abstract methods (with a body).
public class AbstractClassDemo {

    public static void main(String[] args) {
        // AbstractAnimal animal = new AbstractAnimal();  // compile error: abstract
        AbstractAnimal animal = new Lion();
        animal.eat();
        animal.sound();
        animal.sleep();
    }
}

abstract class AbstractAnimal {
    abstract void sound();          // subclass MUST implement

    void eat() {                    // subclass inherits directly
        System.out.println("This animal eats food.");
    }

    void sleep() {
        System.out.println("This animal sleeps.");
    }
}

class Lion extends AbstractAnimal {
    @Override
    void sound() {
        System.out.println("Lion roars.");
    }
}
