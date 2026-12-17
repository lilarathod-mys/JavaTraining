package com.bri8.topic2.oop;

/**
 * SmartPhone implements TWO interfaces.
 * Java does not support multiple inheritance with classes,
 * but it supports multiple inheritance using interfaces.
 */
public class SmartMobile implements Camera, MusicPlayer {

    @Override
    public void takePhoto() {
        System.out.println("Taking a photo using SmartPhone camera...");
    }

    @Override
    public void playMusic() {
        System.out.println("Playing music on SmartPhone...");
    }

    // Because both interfaces have deviceInfo(), we must override it.
    @Override
    public void deviceInfo() {
        System.out.println("SmartPhone combines multiple features:");
        Camera.super.deviceInfo();      // call Camera's default method
        MusicPlayer.super.deviceInfo(); // call MusicPlayer's default method
    }
}
