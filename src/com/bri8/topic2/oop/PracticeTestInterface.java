package com.bri8.topic2.oop;

// Session 2, Slide 26 - Practice Problem 2
// Create an interface named Test with void talk() and void walk(), then
// implement it in a class.
public class PracticeTestInterface {

    public static void main(String[] args) {
        Test person = new Person();
        person.talk();
        person.walk();
    }
}

interface Test {
    void talk();

    void walk();
}

class Person implements Test {

    @Override
    public void talk() {
        System.out.println("The person is talking.");
    }

    @Override
    public void walk() {
        System.out.println("The person is walking.");
    }
}
