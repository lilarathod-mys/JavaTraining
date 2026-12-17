package com.bri8.topic5.threads;

// 1. Extend the Thread class
class MyThread extends Thread {
	@Override
	public void run() {
		// Code executed by the new thread
		for (int i = 1; i <= 3; i++) {
			System.out.println("Child Thread: " + i);
			try {
				Thread.sleep(500);
				// Pause briefly to let main thread interleave
			} catch (InterruptedException e) {
				System.out.println("Thread interrupted.");
			}
		}
	}
}

public class ExtendThreadDemo {
	public static void main(String[] args) {
		// 2. Instantiate the thread object
		MyThread t = new MyThread();
		// 3. Start the thread (calls the run() method in a new path of execution)
		t.start();
		// Code executed by the main thread
		for (int i = 1; i <= 3; i++) {
			System.out.println("Main Thread: " + i);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				System.out.println("Main interrupted.");
			}
		}
	}
}