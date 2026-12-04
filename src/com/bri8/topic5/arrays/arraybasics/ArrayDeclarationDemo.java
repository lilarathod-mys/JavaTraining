package com.bri8.topic5.arrays.arraybasics;

// Session 5, Slides 47-48: Declaring an array variable
// A declaration creates a reference variable; it does not allocate the array.
public class ArrayDeclarationDemo {

    public static void main(String[] args) {
        int[] numbers;          // preferred style
        double myList[];        // also valid, but not preferred

        numbers = null;
        myList = null;

        System.out.println("numbers is null: " + (numbers == null));
        System.out.println("myList is null : " + (myList == null));
        System.out.println("No array storage has been allocated yet.");
    }
}
