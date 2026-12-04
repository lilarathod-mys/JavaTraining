package com.bri8.topic5.arrays.arraybasics;

// Session 5, Slide 57: The enhanced for loop (for-each)
public class ForEachLoopDemo {

    public static void main(String[] args) {
        double[] myList = {5.6, 4.5, 3.3, 13.2, 4.0};

        // Read: "for each element e in myList, do the following"
        for (double e : myList) {
            System.out.println(e);
        }

        String[] names = {"Anita", "Bala", "Chitra"};
        for (String name : names) {
            System.out.println("Hello " + name);
        }
    }
}
