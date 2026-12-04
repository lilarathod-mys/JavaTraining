package com.bri8.topic2.oop;

// Session 2, Slide 26 - Practice Problem 3
// Make Beagle a subclass of Dog. Running the program prints:
// woof!
// arf arf
public class PracticeBeagleDog {

    public static void main(String[] args) {
        PracticeBeagle beagle = new PracticeBeagle();
        beagle.speak();
    }
}

class PracticeDog {
    void speak() {
        System.out.println("woof!");
    }
}

class PracticeBeagle extends PracticeDog {

    @Override
    void speak() {
        super.speak();              // call the Dog version first
        System.out.println("arf arf");
    }
}
