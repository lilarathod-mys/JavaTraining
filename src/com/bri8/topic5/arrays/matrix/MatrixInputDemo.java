package com.bri8.topic5.arrays.matrix;

// Session 5, Slide 73: Initializing a two-dimensional array with user input
import java.util.Scanner;

public class MatrixInputDemo {

    public static void main(String[] args) {
        int[][] matrix = new int[3][4];
        Scanner input = new Scanner(System.in);

        System.out.println("Enter " + matrix.length + " rows and "
                + matrix[0].length + " columns:");

        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                matrix[row][column] = input.nextInt();
            }
        }

        System.out.println("You entered:");
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                System.out.printf("%4d", matrix[row][column]);
            }
            System.out.println();
        }

        input.close();
    }
}
