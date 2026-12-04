package com.bri8.topic3.operators;

// Session 3, Slide 16: char arithmetic
// A char used in arithmetic is promoted to its Unicode integer value.
public class CharArithmeticDemo {

    public static void main(String[] args) {
        int i = '2' + '3';                       // 50 + 51 = 101
        System.out.println("i is " + i);

        int j = 2 + 'a';                         // 2 + 97 = 99
        System.out.println("j is " + j);
        System.out.println(j + " is the Unicode for character " + (char) j);

        System.out.println("Chapter " + '2');    // string concatenation
    }
}
