// ------------------------------------------------------------------
// 3. Creating a thread by implementing Runnable
// ------------------------------------------------------------------
package com.bri8.topic5.threads;

class ExClass implements Runnable {
	private String name;

	public ExClass(String name) {
		this.name = name;
	}

	@Override
	public void run() {
		for (int i = 1; i <= 5; i++) {
			System.out.println(name + " : " + i);
			try {
				Thread.sleep(100);
				// suspend for 100 ms
			} catch (InterruptedException e) {
				System.out.println(name + " interrupted");
			}
		}
		System.out.println("EXITING " + name);
	}
}

class RunnableThreadDemo {
	public static void main(String[] args) {
		Thread mt1 = new Thread(new ExClass("ONE"));
		Thread mt2 = new Thread(new ExClass("TWO"));
		Thread mt3 = new Thread(new ExClass("THREE"));
		mt1.start();
		mt2.start();
		mt3.start();
		System.out.println("EXITING MAIN");
	}
}