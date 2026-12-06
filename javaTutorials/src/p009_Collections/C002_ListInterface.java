package p009_Collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.Vector;

public class C002_ListInterface {

//	List(Interface) - extends Collection(Interface)
//	1) Stores elements in ordered format.
//	2) Supports index-based access.
//	3) Allows duplicate elements.
//	4) 'ArrayList', 'LinkedList', & 'Vector' these Classes implements 'List' Interface
//	5) 'Stack' Class extends Vector Class and follows LIFO (Last In First Out).

//	Doubly Linked List
//	Each Element has two links that are previous and next. 
//	Previous link points towards previous element & Next link points towards next element

//	Feature			ArrayList		LinkedList
//	Implements		List			List + Deque
//	Nature			Dynamic Array	Doubly Linked List
//	Duplicate		Allowed			Allowed
//	Null			Allowed			Allowed
//	Random Access	Yes				No
//	Retrieval		Fast			Slow
//	Insert/Delete	Slow			Fast

	public static void main(String[] args) {

//		1) ArrayList
		List<String> arrayList = new ArrayList<>();
//		Adding elements to an arrayList
		arrayList.add("Java");
		arrayList.add("Selenium");
		arrayList.add("TestNG");
		arrayList.add("Java");
		arrayList.add(null);
		System.out.println("ArrayList: " + arrayList);

		System.out.println("Size: " + arrayList.size()); // get the size of an arrayList
		System.out.println("Contains: " + arrayList.contains("Java")); // check arrayList contains element
		System.out.println("Is Empty ? " + arrayList.isEmpty()); // check is arrayList empty or not

		System.out.println("Element at Index 1: " + arrayList.get(1)); // get the element of specific index
		arrayList.set(1, "Playwright"); // update the element of specific index
		System.out.println("After updating: " + arrayList);

		arrayList.remove(2); // remove the specific index from an arrayList
		System.out.println("After removing: " + arrayList);

		System.out.println();

//		------------------------------------------------------------------------------------------------

//		2) LinkedList
		LinkedList<String> linkedList = new LinkedList<>();
		linkedList.add("Chrome");
		linkedList.add("Edge");
		linkedList.add("Firefox");
		System.out.println(linkedList);

		linkedList.addFirst("Safari"); // Adding the element as first in the linkedList
		linkedList.addLast("Opera"); // Adding the element as last in the linkedList
		System.out.println("After addFirst/addLast: " + linkedList);
		System.out.println("First Element: " + linkedList.getFirst()); // getting first element from the linkedList
		System.out.println("Last Element: " + linkedList.getLast()); // getting first element from the linkedList

		System.out.println();

//		------------------------------------------------------------------------------------------------

//		3) Vector
		Vector<String> vector = new Vector<>();
		vector.add("A");
		vector.add("B");
		vector.add("C");
		System.out.println(vector);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		4) Stack
		Stack<String> stack = new Stack<>();
		stack.push("Java");
		stack.push("Selenium");
		stack.push("API");
		stack.push("CSharp");
		System.out.println(stack);

		System.out.println("Top Element: " + stack.peek()); // returns top element
		System.out.println("Removed Element: " + stack.pop()); // returns and removes top element
		System.out.println("After pop(): " + stack);
	}
}