// ------------------------------------------------------------------
// 1. Current thread - name, priority
// ------------------------------------------------------------------
package com.bri8.topic5.threads;

class CurrentThreadDemo {
	public static void main(String[] args) {
		Thread t = Thread.currentThread();
		System.out.println("CURRENT THREAD = " + t);
		t.setName("NewThread");
		t.setPriority(t.getPriority() - 1);
		System.out.println("CURRENT THREAD = " + t);
		System.out.println("NAME = " + t.getName());
		System.out.println("PRIORITY = " + t.getPriority());
		//improve this method to print the thread's state and whether it is alive or not
		
		
	}
}