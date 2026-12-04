package com.bri8.topic2.oop;

// Session 2, Slides 12-14: Inheritance
// A subclass (child) extends a superclass (parent) and reuses its members.
public class InheritanceDemo {

    public static void main(String[] args) {
        InheritanceDog dog = new InheritanceDog("Tommy", "Labrador");
        dog.eat();       // inherited from InheritanceAnimal
        dog.bark();      // defined in InheritanceDog
        dog.display();
    }
}

class InheritanceAnimal {
    private final String name;

    InheritanceAnimal(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    void eat() {
        System.out.println(name + " is eating.");
    }
}

class InheritanceDog extends InheritanceAnimal {
    private final String breed;

    InheritanceDog(String name, String breed) {
        super(name);             // call the parent constructor
        this.breed = breed;
    }

    void bark() {
        System.out.println(getName() + " says woof!");
    }

    void display() {
        System.out.println(getName() + " is a " + breed + ".");
    }
}
