package com.bri8.topic5.arrays.arraybasics;

// Session 5, Slide 50: Array size and default element values
// numeric primitives -> 0, char -> '\u0000', boolean -> false, objects -> null
public class ArrayDefaultValuesDemo {

    public static void main(String[] args) {
        int[] ints = new int[3];
        double[] doubles = new double[3];
        char[] chars = new char[3];
        boolean[] flags = new boolean[3];
        String[] names = new String[3];

        System.out.println("int[0]     = " + ints[0]);
        System.out.println("double[0]  = " + doubles[0]);
        System.out.println("char[0]    = '" + chars[0] + "' (Unicode " + (int) chars[0] + ")");
        System.out.println("boolean[0] = " + flags[0]);
        System.out.println("String[0]  = " + names[0]);
    }
}
