package com.bri8.topic5.arrays.conditions;

// Session 5, Slide 5: Compound statements (a block of statements in a branch)
public class CompoundIfDemo {

    public static void main(String[] args) {
        int age = 16;
        int voterCount = 10;
        int ineligibleCount = 5;

        if (age < 18) {
            voterCount -= 1;
            ineligibleCount += 1;
        }

        System.out.println("Voters     : " + voterCount);
        System.out.println("Ineligible : " + ineligibleCount);
    }
}
