package com.bri8.topic5.arrays.switchternary;

// Session 5, Slide 28: Conditional (ternary) operator
public class TernaryOperatorDemo {

    public static void main(String[] args) {
        int n1 = 25;
        int n2 = 40;

        // Traditional if-else
        int max;
        if (n1 > n2) {
            max = n1;
        } else {
            max = n2;
        }
        System.out.println("max using if-else: " + max);

        // The same logic with ? :
        max = (n1 > n2) ? n1 : n2;
        System.out.println("max using ?:      " + max);

        String result = (n1 % 2 == 0) ? "even" : "odd";
        System.out.println(n1 + " is " + result);
    }
}
