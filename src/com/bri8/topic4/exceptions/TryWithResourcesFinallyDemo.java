package com.bri8.topic4.exceptions;

import java.io.FileOutputStream;
import java.nio.file.Path;

/**
 * Session 4, Slide 6: try-with-resources together with a finally block.
 *
 * Order of events: try body -> resource is closed -> catch (if needed) ->
 * finally. The finally block runs AFTER the resource has been closed.
 */
public class TryWithResourcesFinallyDemo {

    public static void main(String[] args) {
        System.out.println("=== try-with-resources with finally ===");

        Path file = Path.of(System.getProperty("java.io.tmpdir"), "ict-try-finally-demo.txt");

        try (FileOutputStream output = new FileOutputStream(file.toFile())) {
            String message = "Welcome to ICT Academy!";
            output.write(message.getBytes());
            System.out.println("Data written successfully!");
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            System.out.println("Finally executes after closing of declared resources.");
        }
    }
}
