package com.bri8.topic5.arrays.conditions;

// Session 5, Slides 3-4: if-else statement
public class IfElseDemo {

    public static void main(String[] args) {
        int age = 16;

        if (age < 18) {
            System.out.println("Can't vote");
        } else {
            System.out.println("Can vote");
        }

        age = 20;
        if (age < 18) {
            System.out.println("Can't vote");
        } else {
            System.out.println("Can vote");
        }
    }
}
