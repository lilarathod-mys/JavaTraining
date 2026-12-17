package com.bri8.topic1.intro;

// Session 1, Slide 2 (speaker notes): static block executes before main().
// Expected output:
// Static block
// Static method
public class StaticBlockDemo {

	  static {
	        System.out.println("Static block 2");
	    }

    static {
        System.out.println("Static block");
    }

  
    public static void main(String[] args) {
        System.out.println("Static method");
    }
}
