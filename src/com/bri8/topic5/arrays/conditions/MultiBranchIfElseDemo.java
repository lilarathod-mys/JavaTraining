package com.bri8.topic5.arrays.conditions;

// Session 5, Slide 22: Multi-branch if-else-if statement
public class MultiBranchIfElseDemo {

    public static void main(String[] args) {
        int mark = 78;

        if (mark >= 90) {
            System.out.println("Grade A");
        } else if (mark >= 75) {
            System.out.println("Grade B");
        } else if (mark >= 60) {
            System.out.println("Grade C");
        } else if (mark >= 50) {
            System.out.println("Grade D");
        } else {
            System.out.println("Grade F");
        }
    }
}
