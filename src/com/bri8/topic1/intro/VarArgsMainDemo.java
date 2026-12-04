package com.bri8.topic1.intro;

// Session 1, Slide 2 (speaker notes): main(String... args) is also a valid
// entry point. String... is a variable-length argument list.
// Run with: java VarArgsMainDemo Java is portable
public class VarArgsMainDemo {

    public static void main(String... args) {
        System.out.println("Number of command line arguments: " + args.length);
        for (String arg : args) {
            System.out.println(arg);
        }
    }
}
