package com.bri8.topic5.arrays.whileloops;

// Session 5, Slides 33-34: do-while loop (exit controlled)
// The body executes at least once, even if the condition is false.
public class DoWhileLoopDemo {

    public static void main(String[] args) {
        int i = 1;

        do {
            System.out.println("i = " + i);
            i++;
        } while (i <= 5);

        // Condition is false from the start, but the body still runs once.
        int number = 10;
        do {
            System.out.println("Body executed once even though number <= 5 is false");
        } while (number <= 5);
    }
}
