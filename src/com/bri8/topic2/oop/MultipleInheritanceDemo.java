package com.bri8.topic2.oop;

/**
 * Beginner example: Multiple inheritance in Java using interfaces.
 */
public class MultipleInheritanceDemo {
    public static void main(String[] args) {
        System.out.println("=== Multiple Inheritance Example (Using Interfaces) ===");

        SmartMobile phone = new SmartMobile();
        phone.takePhoto();   // from Camera interface
        phone.playMusic();   // from MusicPlayer interface
        phone.deviceInfo();  // overridden in SmartPhone

        System.out.println();
        System.out.println("Using interface references:");
        Camera camera = phone;
        MusicPlayer musicPlayer = phone;
        camera.takePhoto();
        musicPlayer.playMusic();

        System.out.println();
        System.out.println("Note: Java supports multiple inheritance with interfaces, not with classes.");
    }
}
