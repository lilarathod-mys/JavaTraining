package com.bri8.topic3.operators;

// Session 3, Slide 6: Augmented assignment operators
// +=, -=, *=, /= and %= combine an arithmetic operation with assignment.
public class AugmentedAssignmentDemo {

    public static void main(String[] args) {
        int number = 10;

        number += 5;
        System.out.println("after += 5 : " + number);   // 15

        number -= 3;
        System.out.println("after -= 3 : " + number);   // 12

        number *= 2;
        System.out.println("after *= 2 : " + number);   // 24

        number /= 4;
        System.out.println("after /= 4 : " + number);   // 6

        number %= 4;
        System.out.println("after %= 4 : " + number);   // 2
    }
}
