package com.bri8.topic3.operators;

// Session 3, Slide 14: TestBooleanOperators.java
// Demonstrates the logical operators &&, || and ^ (exclusive OR).
// The slide has a small typo in the third println; it is corrected here.
import java.util.Scanner;

public class TestBooleanOperators {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        if (number % 2 == 0 && number % 3 == 0) {
            System.out.println(number + " is divisible by 2 and 3.");
        }

        if (number % 2 == 0 || number % 3 == 0) {
            System.out.println(number + " is divisible by 2 or 3.");
        }

        if (number % 2 == 0 ^ number % 3 == 0) {
            System.out.println(number + " is divisible by 2 or 3, but not both.");
        }

        input.close();
    }
}
