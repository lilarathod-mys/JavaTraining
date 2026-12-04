package com.bri8.topic5.arrays.conditions;

// Session 5, Slides 17-21: Nested if-else statements
public class NestedIfElseDemo {

    public static void main(String[] args) {
        int score = 95;
        boolean certified = true;

        if (score > 90) {
            if (certified) {
                System.out.println("Tier1 company placement");
            } else {
                System.out.println("Other tier company placement");
            }
        } else {
            if (certified) {
                System.out.println("Other company internship");
            } else {
                System.out.println("No Internship from any company");
            }
        }
    }
}
