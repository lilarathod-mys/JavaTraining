package com.bri8.topic5.arrays.arraymethods;

// Session 5, Slide 61: Passing primitive values vs array references
// A primitive argument is passed by value; an array argument is a reference,
// so changes to its elements are visible to the caller.
public class PassByValueArrayDemo {

    public static void main(String[] args) {
        int x = 1;
        int[] y = new int[10];

        m(x, y);

        System.out.println("x is " + x);          // 1 (unchanged)
        System.out.println("y[0] is " + y[0]);    // 5555 (changed)
    }

    public static void m(int number, int[] numbers) {
        number = 1001;             // local copy changed only
        numbers[0] = 5555;         // array contents changed
    }
}
