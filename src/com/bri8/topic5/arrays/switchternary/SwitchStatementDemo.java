package com.bri8.topic5.arrays.switchternary;

// Session 5, Slides 23-27: switch statement with a char controlling value.
// NOTE: the slide contains case 'D' twice (which is a compile error).
// This version keeps the intended meaning: A/B/C -> Pass, D -> Debarred.
public class SwitchStatementDemo {

    public static void main(String[] args) {
        char grade = 'B';

        switch (grade) {
            case 'A':
            case 'B':
            case 'C':
                System.out.println("Pass");
                break;
            case 'D':
                System.out.println("Debarred");
                break;
            case 'W':
                System.out.println("Withdrawn");
                break;
            default:
                System.out.println("Failed");
        }
    }
}
