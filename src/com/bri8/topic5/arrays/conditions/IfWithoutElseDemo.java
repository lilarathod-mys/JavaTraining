package com.bri8.topic5.arrays.conditions;

// Session 5, Slide 6: if without an else part
// When the condition is false, no action occurs.
public class IfWithoutElseDemo {

    public static void main(String[] args) {
        int age = 16;
        int voterCount = 10;

        if (age > 18) {
            voterCount += 1;
        }

        System.out.println("Voter count: " + voterCount);  // unchanged
    }
}
