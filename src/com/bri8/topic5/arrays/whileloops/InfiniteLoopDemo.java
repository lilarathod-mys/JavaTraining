package com.bri8.topic5.arrays.whileloops;

// Session 5, Slide 35: Infinite loops
// A loop whose condition never becomes false is infinite. This demo creates
// one deliberately but uses a break so the program terminates.
public class InfiniteLoopDemo {

    public static void main(String[] args) {
        int n = 10;
        int x = 3;
        int iterations = 0;

        while (x < n) {
            System.out.println("x = " + x);
            x--;                       // x gets smaller, so x < n stays true
            iterations++;
            if (iterations == 3) {     // safety stop for this demonstration
                System.out.println("Stopped the infinite loop after 3 iterations.");
                break;
            }
        }
    }
}
