package com.bri8.topic4.programs;

// Session 4, Slide 10: Every class in one file can have its own main method.
// Run each class separately:
//   java FirstMain
//   java SecondMain
//   java ThirdMain
// Running this file's public class calls all three for convenience.
public class MultipleMainMethodsDemo {

    public static void main(String[] args) {
        FirstMain.main(args);
        SecondMain.main(args);
        ThirdMain.main(args);
    }
}

class FirstMain {
    public static void main(String[] args) {
        System.out.println("i am main method in first class");
    }
}

class SecondMain {
    public static void main(String[] args) {
        System.out.println("i am main method in second class");
    }
}

class ThirdMain {
    public static void main(String[] args) {
        System.out.println("i am main method in third class");
    }
}
