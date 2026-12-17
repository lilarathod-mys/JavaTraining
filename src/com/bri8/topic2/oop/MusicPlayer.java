package com.bri8.topic2.oop;

// Second interface (parent type 2)
interface MusicPlayer {
    void playMusic();

    // default method with same name as Camera.deviceInfo()
    default void deviceInfo() {
        System.out.println("MusicPlayer feature: can play music.");
    }
}
