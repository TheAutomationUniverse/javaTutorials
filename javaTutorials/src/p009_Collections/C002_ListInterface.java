package p009_Collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.Vector;

public class C002_ListInterface {

//	List Interface
//
//	List stores data in insertion order.
//	List allows duplicate values.
//	List allows multiple null values.
//	List supports indexing.
//
// Common Implementations:
//	1. ArrayList
//	2. LinkedList
//	3. Vector
//	4. Stack
//
// Most commonly used:
//	ArrayList
//	LinkedList

	public static void main(String[] args) {

		System.out.println("========== ArrayList ==========\n");

		List<String> arrayList = new ArrayList<>();

//		add()
		arrayList.add("Java");
		arrayList.add("Selenium");
		arrayList.add("TestNG");
		arrayList.add("Java");
		arrayList.add(null);

		System.out.println("ArrayList: " + arrayList);

//		size()
		System.out.println("Size: " + arrayList.size());

//		get(index)
		System.out.println("Element at Index 1: "
				+ arrayList.get(1));

//		set(index,value)
		arrayList.set(1, "Playwright");

		System.out.println("After set(): "
				+ arrayList);

//		remove(index)
		arrayList.remove(2);

		System.out.println("After remove(): "
				+ arrayList);

//		contains()
		System.out.println("Contains Java ? "
				+ arrayList.contains("Java"));

//		isEmpty()
		System.out.println("Is Empty ? "
				+ arrayList.isEmpty());

		System.out.println();

//		-----------------------------------------------------

		System.out.println("========== LinkedList ==========\n");

		LinkedList<String> linkedList =
				new LinkedList<>();

		linkedList.add("Chrome");
		linkedList.add("Edge");
		linkedList.add("Firefox");

		System.out.println(linkedList);

//		addFirst()
		linkedList.addFirst("Safari");

//		addLast()
		linkedList.addLast("Opera");

		System.out.println("After addFirst/addLast(): "
				+ linkedList);

//		getFirst()
		System.out.println("First Element: "
				+ linkedList.getFirst());

//		getLast()
		System.out.println("Last Element: "
				+ linkedList.getLast());

		System.out.println();

//		-----------------------------------------------------

		System.out.println("========== Vector ==========\n");

		Vector<String> vector = new Vector<>();

		vector.add("A");
		vector.add("B");
		vector.add("C");

		System.out.println(vector);

		System.out.println();

//		-----------------------------------------------------

		System.out.println("========== Stack ==========\n");

		Stack<String> stack = new Stack<>();

//		push()
		stack.push("Java");
		stack.push("Selenium");
		stack.push("API");

		System.out.println(stack);

//		peek()
		System.out.println("Top Element: "
				+ stack.peek());

//		pop()
		System.out.println("Removed Element: "
				+ stack.pop());

		System.out.println("After pop(): "
				+ stack);
	}
}