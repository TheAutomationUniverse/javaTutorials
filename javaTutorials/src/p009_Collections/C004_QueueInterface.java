package p009_Collections;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.PriorityQueue;
import java.util.Queue;

public class C004_QueueInterface {

//	Queue(Interface) - extends Collection(Interface)
//	1) Queue is used to hold elements before processing.
//	2) Queue generally follows FIFO (First In First Out) ordering.
//	3) Queue implementations may allow duplicate elements.
//	4) Most Queue implementations do not allow null values.
//	5) 'PriorityQueue' Class implements 'Queue' Interface.
//	6) PriorityQueue processes elements according to priority, not insertion order.
//	7) 'ArrayDeque' & 'LinkedList' these Classes implements 'Deque' Interface which extends 'Queue' Interface.
//	8) Deque - Double Ended Queue - Elements can be added and removed from both ends.

	public static void main(String[] args) {

//		1) PriorityQueue
		Queue<String> priorityQueue = new PriorityQueue<>();
//		Adding elements to priorityQueue
		priorityQueue.offer("Java");
		priorityQueue.offer("Selenium");
		priorityQueue.offer("API");
		priorityQueue.offer("Playwright");
		System.out.println(priorityQueue);

		System.out.println("Size: " + priorityQueue.size()); // get the size of priorityQueue
		System.out.println("Contains: " + priorityQueue.contains("API")); // check priorityQueue contains element
		System.out.println("Is Empty ? " + priorityQueue.isEmpty()); // check is priorityQueue empty or not

		System.out.println("Peek: " + priorityQueue.peek()); // returns first element of priorityQueue
		System.out.println("Poll: " + priorityQueue.poll()); // returns and removes first element of priorityQueue
		System.out.println("After Poll: " + priorityQueue);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		2) ArrayDeque
		Deque<String> arrayDeque = new ArrayDeque<>();
		arrayDeque.offerFirst("Java");
		arrayDeque.offerLast("Selenium");
		arrayDeque.offerLast("API");
		arrayDeque.offerFirst("Playwright");
		System.out.println("ArrayDeque: " + arrayDeque);

		System.out.println("First Element: " + arrayDeque.peekFirst());
		System.out.println("Last Element: " + arrayDeque.peekLast());

		System.out.println("Remove First: " + arrayDeque.pollFirst());
		System.out.println("Remove Last: " + arrayDeque.pollLast());
		System.out.println("After Removal: " + arrayDeque);
	}
}