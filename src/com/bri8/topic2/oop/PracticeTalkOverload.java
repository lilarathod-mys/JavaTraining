package com.bri8.topic2.oop;

// Session 2, Slide 26 - Practice Problem 1
// Overload the talk() method so that one version prints "Hello" and the
// other prints "Hello" followed by a name.
public class PracticeTalkOverload {

    public static void main(String[] args) {
        Speaker speaker = new Speaker();
        speaker.talk();
        speaker.talk("Anita");
    }
}

class Speaker {

    void talk() {
        System.out.println("Hello");
    }

    // Overloaded method: same name, different parameter list.
    void talk(String name) {
        System.out.println("Hello " + name);
    }
}
