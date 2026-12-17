package com.bri8.topic5.arrays.arrayalgorithms;

// Session 5, Slides 62-63: Swapping array elements
// Swapping two primitive values does not affect the array.
// Swapping elements through an array reference does.
public class SwapArrayDemo {
	  
    
	 public static void main(String[] args) {
       
		 int[] a = {1, 2};
        System.out.println("Before invoking swap");
        System.out.println("array is {" + a[0] + ", " + a[1] + "}");
        swap(a[0],a[1]);
        System.out.println("After invoking swap");
        System.out.println("array is {" + a[0] + ", " + a[1] + "}");

        System.out.println("Before invoking swapFirstTwoInArray");
        System.out.println("array is {" + a[0] + ", " + a[1] + "}");
        swapFirstTwoInArray(a);
        System.out.println("After invoking swapFirstTwoInArray");
        System.out.println("array is {" + a[0] + ", " + a[1] + "}");
    }

    public static void swap(int n1,int n2) {
        int temp = n1;
        n1 = n2;
        n2 = temp;
        System.out.println("Inside swap n1: "+n1+" n2:"+n2);
    }

    public static void swapFirstTwoInArray(int[] array) {
        int temp = array[0];
        array[0] = array[1];
        array[1] = temp;
    }
}
