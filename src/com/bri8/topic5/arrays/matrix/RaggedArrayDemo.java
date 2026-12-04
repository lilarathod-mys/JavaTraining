package com.bri8.topic5.arrays.matrix;

// Session 5, Slides 71-72: Ragged arrays
// Each row of a two-dimensional array is itself an array, so rows may have
// different lengths.
public class RaggedArrayDemo {

    public static void main(String[] args) {
        int[][] triangleArray = new int[5][];

        triangleArray[0] = new int[5];
        triangleArray[1] = new int[4];
        triangleArray[2] = new int[3];
        triangleArray[3] = new int[2];
        triangleArray[4] = new int[1];

        triangleArray[0][3] = 50;
        triangleArray[4][0] = 45;

        for (int row = 0; row < triangleArray.length; row++) {
            for (int column = 0; column < triangleArray[row].length; column++) {
                System.out.printf("%4d", triangleArray[row][column]);
            }
            System.out.println();
        }
    }
}
