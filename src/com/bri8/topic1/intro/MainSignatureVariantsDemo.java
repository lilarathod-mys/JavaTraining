package com.bri8.topic1.intro;

// Session 1, Slide 2 (speaker notes): modifier order does not matter.
// static public void main(String[] x) is the same entry point as
// public static void main(String[] args). The array name is also arbitrary.
public class MainSignatureVariantsDemo {
	public static void main(String... x) {
	//public static void main(String[] x) {
        System.out.println("main() also works with 'static public' and a different array name.");
        System.out.println("Number of arguments: " + x.length);
        for(String item: x)
        System.out.println(item+"  ");
    }
}
