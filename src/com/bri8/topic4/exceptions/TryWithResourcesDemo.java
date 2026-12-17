package com.bri8.topic4.exceptions;

import java.io.FileOutputStream;
import java.nio.file.Path;

/**
 * Session 4, Slides 2-3: try-with-resources with one resource.
 *
 * FileOutputStream implements AutoCloseable, so the try block closes it
 * automatically at the end - no finally block is needed.
 */
public class TryWithResourcesDemo {

    public static void main(String[] args) {
        System.out.println("=== try-with-resources (one resource) ===");

        Path file = Path.of(System.getProperty("java.io.tmpdir"), "ict-exception-demo.txt");
        String message = "WELCOME BACK!";

        try (FileOutputStream output = new FileOutputStream(file.toFile())) {
            byte[] bytes = message.getBytes();
            output.write(bytes);
            System.out.println("Message written to file successfully!");
            System.out.println("File: " + file.toAbsolutePath());
        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println("The stream is already closed here.");
    }
}
