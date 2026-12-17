package com.bri8.topic5.threads;
//import java.io.*;
//import java.util.*;

class MyThread1 extends Thread{
    
    // initiated run method for Thread
    public void run(){
        
      	String str = "Thread Started Running...";
        System.out.println(str);
    }
}

public class DemoThread1{
    
  	public static void main(String args[]){
  	    
      	MyThread1 t1 = new MyThread1();
      	t1.start();
    }
}