package com.bri8.topic4.exceptions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Session 1, Slides 11-12: checked exceptions.
 *
 * Checked exceptions are checked at compile time. A method that can throw
 * one must either declare it with "throws" or handle it with try/catch.
 */
public class CheckedExceptionDemo {

    public static void main(String[] args) {
        System.out.println("=== Checked exceptions (checked at compile time) ===");

        try {
            pause(10);
            System.out.println("pause() finished without interruption.");
        } catch (InterruptedException e) {
            System.out.println("Caught InterruptedException: " + e.getMessage());
            Thread.currentThread().interrupt();
        }

        try {
            String text = readFile(Path.of("this-file-does-not-exist.txt"));
            System.out.println(text);
        } catch (IOException e) {
            System.out.println("Caught IOException: " + e);
        }

        System.out.println();
        System.out.println("Both checked exceptions were handled, so the program continues.");
    }

    // The compiler requires callers to deal with InterruptedException.
    private static void pause(long milliseconds) throws InterruptedException {
        Thread.sleep(milliseconds);
    }

    // Files.readString throws IOException, so this method declares it too.
    private static String readFile(Path path) throws IOException {
        return Files.readString(path);
    }
}
