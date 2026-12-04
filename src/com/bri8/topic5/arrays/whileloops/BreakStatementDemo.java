package com.bri8.topic5.arrays.whileloops;

// Session 5, Slide 40: break statement
// break exits only the innermost loop that contains it.
public class BreakStatementDemo {

    public static void main(String[] args) {
        for (int number = 10; number <= 100; number++) {
            if (number % 7 == 0) {
                System.out.println("First number divisible by 7: " + number);
                break;
            }
        }

        // Nested loops: break exits only the inner loop.
        for (int row = 1; row <= 3; row++) {
            for (int column = 1; column <= 5; column++) {
                if (column == 3) {
                    break;
                }
                System.out.println("row " + row + ", column " + column);
            }
        }
    }
}
