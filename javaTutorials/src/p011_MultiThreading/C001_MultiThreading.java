package p011_MultiThreading;

public class C001_MultiThreading {

//	Multithreading - It is the process of executing multiple threads simultaneously.
//	1) A Thread is the smallest unit of execution.
//	2) Used to improve application performance and responsiveness.

//	Thread Creation:
//	A) Extending Thread Class
//	B) Implementing Runnable Interface

//	Thread Lifecycle:
//	New -> Runnable -> Running -> Terminated

//	Common Methods: start(), run(), sleep(), join()

	public static void main(String[] args) throws InterruptedException {

//		1) Thread Class
		ThreadClass threadClass = new ThreadClass();
		threadClass.start();
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		2) Runnable Interface
		Thread runnableThread = new Thread(new RunnableClass());
		runnableThread.start();
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		3) sleep()
		System.out.println("Sleep Started");
		Thread.sleep(2000);
		System.out.println("Sleep Completed");
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		4) join()
		Thread joinThread = new Thread(() -> {
			for (int i = 1; i <= 3; i++) {
				System.out.println("Child Thread : " + i);
			}
		});
		joinThread.start();
		joinThread.join();
		System.out.println("Main Thread Continues");
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		5) Synchronization
		Counter counter = new Counter();
		Thread thread1 = new Thread(() -> {
			for (int i = 0; i < 1000; i++) {
				counter.increment();
			}
		});
		Thread thread2 = new Thread(() -> {
			for (int i = 0; i < 1000; i++) {
				counter.increment();
			}
		});
		thread1.start();
		thread2.start();
		thread1.join();
		thread2.join();
		System.out.println("Counter Value : " + counter.count);
	}
}

// Extending Thread Class
class ThreadClass extends Thread {
	@Override
	public void run() {
		System.out.println("Thread Class Executed");
	}
}

//------------------------------------------------------------------------------------------------

// Implementing Runnable Interface
class RunnableClass implements Runnable {
	@Override
	public void run() {
		System.out.println("Runnable Interface Executed");
	}
}

//------------------------------------------------------------------------------------------------

// Synchronization Example
class Counter {
	int count = 0;

	synchronized void increment() {
		count++;
	}
}