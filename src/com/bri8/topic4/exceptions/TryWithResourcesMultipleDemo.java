package com.bri8.topic4.exceptions;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.file.Path;

/**
 * Session 4, Slides 4-5: try-with-resources with multiple resources.
 *
 * Resources are separated by semicolons and are all closed automatically,
 * in reverse order. flush() is needed before reading the same file back.
 */
public class TryWithResourcesMultipleDemo {

    public static void main(String[] args) {
        System.out.println("=== try-with-resources (multiple resources) ===");

        Path file = Path.of(System.getProperty("java.io.tmpdir"), "ict-multiple-resources.txt");
        String message = "Welcome to ICT Academy!";

        try (
            FileOutputStream output = new FileOutputStream(file.toFile());
            InputStream input = new FileInputStream(file.toFile())
        ) {
            output.write(message.getBytes());
            output.flush();
            System.out.println("------------Data written into file--------------");
            System.out.println(message);

            DataInputStream reader = new DataInputStream(input);
            int size = input.available();
            byte[] buffer = new byte[size];
            reader.readFully(buffer);
            System.out.println("------------Data read from file--------------");
            System.out.println(new String(buffer));
        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println("Both resources are closed automatically.");
    }
}
