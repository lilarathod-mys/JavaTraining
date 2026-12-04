package com.bri8.topic2.oop;

// Session 2, Slides 22-23: Interfaces
// An interface defines behaviours. A class implements an interface and must
// provide bodies for all of its abstract methods. A class may implement
// more than one interface.
public class InterfaceDemo {

    public static void main(String[] args) {
        SmartPhone phone = new SmartPhone();

        phone.play();
        phone.record();
        phone.call();
    }
}

interface Playable {
    void play();
}

interface Recordable {
    void record();
}

// Multiple inheritance of type is allowed with interfaces.
class SmartPhone implements Playable, Recordable {

    @Override
    public void play() {
        System.out.println("Playing music.");
    }

    @Override
    public void record() {
        System.out.println("Recording audio.");
    }

    void call() {
        System.out.println("Making a call.");
    }
}
