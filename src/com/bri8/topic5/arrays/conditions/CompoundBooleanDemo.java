package com.bri8.topic5.arrays.conditions;

// Session 5, Slides 9-13: Compound Boolean expressions
// && (and), || (or), ! (not), ^ (exclusive or)
public class CompoundBooleanDemo {

    public static void main(String[] args) {
        int score = 85;

        if ((score > 0) && (score <= 100)) {
            System.out.println("Valid score: " + score);
        }

        int quantity = 7;
        double cost = 8.5;
        if ((quantity > 5) || (cost < 10)) {
            System.out.println("Order qualifies for a discount.");
        }

        boolean flag = false;
        System.out.println("!flag = " + (!flag));

        boolean top = true;
        System.out.println("flag ^ top = " + (flag ^ top));   // true: exactly one is true
        System.out.println("(flag || top) && !(flag && top) = "
                + ((flag || top) && !(flag && top)));

        // Valid Java, but invalid in Java: 0 < score <= 100
        // The comparison must be split: score > 0 && score <= 100
    }
}
