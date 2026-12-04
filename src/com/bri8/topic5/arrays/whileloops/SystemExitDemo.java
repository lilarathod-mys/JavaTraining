package com.bri8.topic5.arrays.whileloops;

// Session 5, Slide 41: System.exit(0)
// Terminates the program normally.
public class SystemExitDemo {

    public static void main(String[] args) {
        int count = 0;

        if (count == 0) {
            System.out.println("/ by 0");
            System.exit(0);
        }

        // This line is never reached because the JVM exits above.
        System.out.println("This line will not be printed.");
    }
}
