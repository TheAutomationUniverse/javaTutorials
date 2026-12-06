package p009_Collections;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class C003_SetInterface {

//	Set (Interface) - extends Collection (Interface)
//	1) Doesn't support index-based access.
//	2) Doesn't allow duplicate elements.
//	3) Ordering depends on the implementation.
//	4) 'HashSet' Class implements 'Set' Interface
//	5) 'LinkedHashSet' Class extends 'HashSet' Class and implements 'Set' Interface
//	6) 'SortedSet' Interface extends 'Set' Interface
//	7) 'TreeSet' Class implements 'NavigableSet' Interface which extends 'SortedSet' Interface

//	Q) Difference Between HashSet, LinkedHashSet and TreeSet?
//	Feature			HashSet			LinkedHashSet		TreeSet
//	Duplicates		Not Allowed		Not Allowed			Not Allowed
//	Null Values		One Allowed		One Allowed			Not Allowed
//	Order			No Order		Insertion Order		Sorted Order
//	Performance		Fastest			Slightly Slower		Slowest

	public static void main(String[] args) {

//		1) HashSet
		Set<String> hashSet = new HashSet<>();
//		Adding elements to hashSet
		hashSet.add("Java");
		hashSet.add("Selenium");
		hashSet.add("TestNG");
		hashSet.add("Java"); // duplicate element - It will not add
		hashSet.add(null);
		System.out.println("HashSet : " + hashSet);

		System.out.println("Size: " + hashSet.size()); // get the size of hashSet
		System.out.println("Contains: " + hashSet.contains("Java")); // check hashSet contains element
		System.out.println("Is Empty ? " + hashSet.isEmpty()); // check is hashSet empty or not

		hashSet.remove("TestNG"); // remove the specific element from hashSet
		System.out.println("After remove() : " + hashSet);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		2) LinkedHashSet
		LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
		linkedHashSet.add("Java");
		linkedHashSet.add("Selenium");
		linkedHashSet.add("TestNG");
		linkedHashSet.add("Java");
		linkedHashSet.add(null);
		System.out.println("LinkedHashSet : " + linkedHashSet);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		3) TreeSet
		TreeSet<String> treeSet = new TreeSet<>();
		treeSet.add("Java");
		treeSet.add("Selenium");
		treeSet.add("API");
		treeSet.add("Playwright");
//		treeSet.add(null); // NullPointerException
		System.out.println("TreeSet : " + treeSet);
	}
}