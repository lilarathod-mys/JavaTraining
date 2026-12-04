package com.bri8.topic5.arrays.matrix;

// Session 5, Slides 70, 74-77: Two-dimensional arrays
// Declare, create, fill with random values, print, sum all elements and sum
// each column.
public class TwoDimensionalArrayDemo {

    public static void main(String[] args) {
        int[][] matrix = new int[5][5];      // 5 rows, 5 columns

        // Initialize with random values between 0 and 99.
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                matrix[row][column] = (int) (Math.random() * 100);
            }
        }

        // Print the matrix.
        System.out.println("Matrix:");
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                System.out.printf("%4d", matrix[row][column]);
            }
            System.out.println();
        }

        // Sum all elements.
        int total = 0;
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                total += matrix[row][column];
            }
        }
        System.out.println("Sum of all elements: " + total);

        // Sum elements by column.
        for (int column = 0; column < matrix[0].length; column++) {
            int columnTotal = 0;
            for (int row = 0; row < matrix.length; row++) {
                columnTotal += matrix[row][column];
            }
            System.out.println("Sum for column " + column + " is " + columnTotal);
        }
    }
}
