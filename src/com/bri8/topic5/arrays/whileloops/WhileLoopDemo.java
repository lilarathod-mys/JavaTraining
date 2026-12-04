package com.bri8.topic5.arrays.whileloops;

// Session 5, Slides 30-32: while loop (entry controlled)
public class WhileLoopDemo {

    public static void main(String[] args) {
        int i = 1;
        int sum = 0;

        while (i <= 5) {
            System.out.println("i = " + i);
            sum += i;
            i++;
        }

        System.out.println("Sum = " + sum);
    }
}
