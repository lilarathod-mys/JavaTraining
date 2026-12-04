package com.bri8.topic3.operators;

// Session 3, Slide 15: Casting between char and numeric types
public class CharCastingDemo {

    public static void main(String[] args) {
        // double -> char: the double is first narrowed to int, then to char.
        char ch = (char) 65.25;
        System.out.println("(char) 65.25 = " + ch);        // A

        // char -> int: the character's Unicode value is used.
        int i = (int) 'A';
        System.out.println("(int) 'A'   = " + i);          // 65

        // int -> char
        char fromInt = (char) 66;
        System.out.println("(char) 66   = " + fromInt);    // B

        // Only the lower 16 bits are used when an int is cast to char.
        char lowerBits = (char) 65601;                     // 65601 % 65536 = 65
        System.out.println("(char) 65601 = " + lowerBits); // A
    }
}
