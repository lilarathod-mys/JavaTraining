package com.bri8.topic5.arrays.conditions;

// Session 5, Slides 14-16: Comparing numbers, floating-point values and Strings
public class ComparisonDemo {

    public static void main(String[] args) {
        // Integers and characters: == compares values.
        int a = 3;
        System.out.println("a == 3 : " + (a == 3));

        // Floating-point values should be compared with a tolerance.
        double b = 0.1 + 0.2;
        double c = 0.3;
        double epsilon = 1e-9;
        System.out.println("b == c             : " + (b == c));
        System.out.println("Math.abs(b-c) < eps: " + (Math.abs(b - c) < epsilon));

        // Strings: == compares references, equals() compares contents.
        String s1 = "Java";
        String s2 = new String("Java");

        System.out.println("s1 == s2          : " + (s1 == s2));          // false
        System.out.println("s1.equals(s2)     : " + s1.equals(s2));       // true
        System.out.println("s1.equalsIgnoreCase(\"JAVA\") : " + s1.equalsIgnoreCase("JAVA"));
        System.out.println("s1.compareTo(\"Kotlin\")      : " + s1.compareTo("Kotlin"));
    }
}
