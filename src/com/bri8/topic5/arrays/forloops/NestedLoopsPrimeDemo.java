package com.bri8.topic5.arrays.forloops;

// Session 5, Slide 42: Nested loops - check whether numbers are prime
public class NestedLoopsPrimeDemo {

    public static void main(String[] args) {
        int x = 2;
        int n = 30;

        while (x <= n) {
            boolean flag = false;
            int j = 2;

            do {
                if (x % j == 0 && x != j) {
                    flag = true;
                    break;
                }
                j++;
            } while (j < x);

            if (flag) {
                System.out.println(x + " is Not a prime");
            } else {
                System.out.println(x + " is a prime");
            }
            x += 1;
        }
    }
}
