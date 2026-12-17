package com.bri8.topic2.oop;

// First interface (parent type 1)
interface Camera {
    void takePhoto();

    // default method to show how Java handles common behavior in interfaces
    default void deviceInfo() {
        System.out.println("Camera feature: can take photos.");
    }
}
