package com.bri8.topic1.staticmembers;

/**
 * Demonstrates a static block: runs once when the class is loaded.
 */
public class StaticBlockDemo {
    static final String APP_NAME;
    static final int VERSION;


    
    static {
        System.out.println("Static block executed 2...");
       
    }
    

    static {
        System.out.println("Static block executed: initializing class-level data...");
        APP_NAME = "BRi8 Java Training";
        VERSION = 1;
    }
    public StaticBlockDemo() {
        System.out.println("Constructor executed: object created.");
    }

    public static void main(String[] args) {
        System.out.println("main() started");
        System.out.println(APP_NAME + " v" + VERSION);
        new StaticBlockDemo();
        new StaticBlockDemo();
        System.out.println("Note: static block ran once; constructor ran per object.");
    }
}
