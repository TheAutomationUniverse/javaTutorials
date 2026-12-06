package p009_Collections;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class C005_MapInterface {

//	Map(Interface) - part of Collections Framework but does not extend Collection Interface.
//	1) Stores elements in <Key, Value> format.
//	2) 'Key' must be unique but, 'Value' can be duplicate.
//	3) 'HashMap' & 'Hashtable' these Classes implements 'Map' Interface.
//	4) 'LinkedHashMap' Class extends 'HashMap' Class and implements 'Map' Interface.
//	5) 'TreeMap' Class implements 'NavigableMap' Interface which extends 'SortedMap' Interface which extends 'Map' Interface.
//	6) If the same key is inserted again, the old value is replaced with the new value.

//	Feature				HashMap				LinkedHashMap		Hashtable			TreeMap
//	Order				No Order			Insertion Order		No Order			Sorted Order
//	Duplicate Key		Not Allowed			Not Allowed			Not Allowed			Not Allowed
//	Duplicate Value		Multiple Allowed	Multiple Allowed	Multiple Allowed	Multiple Allowed
//	Null Key			One Allowed			One Allowed			Not Allowed			Not Allowed
//	Null Value			Multiple Allowed	Multiple Allowed	Not Allowed			Multiple Allowed

	public static void main(String[] args) {

//		1) HashMap
		Map<Integer, String> hashMap = new HashMap<>();
//		Adding elements to hashMap
		hashMap.put(101, "Java");
		hashMap.put(102, "Selenium");
		hashMap.put(103, "API");
		hashMap.put(104, "Java");
		hashMap.put(null, "Playwright");
		hashMap.put(105, null);
		System.out.println(hashMap);

		System.out.println("Size: " + hashMap.size()); // get the size of an hashMap
		System.out.println("Contains Key: " + hashMap.containsKey(103)); // check hashMap contains Key
		System.out.println("Contains Value: " + hashMap.containsValue("Java")); // check hashMap contains Value
		System.out.println("Is Empty ? " + hashMap.isEmpty()); // check is hashMap empty or not

		System.out.println("Key 101 Value : " + hashMap.get(101)); // get the Value of specific Key

		hashMap.remove(104); // remove the specific Key Value pair from hashMap
		System.out.println("After Remove : " + hashMap);

		System.out.println("Keys : " + hashMap.keySet()); // get all the Keys
		System.out.println("Values : " + hashMap.values()); // get all the Values

		System.out.println("Entries : " + hashMap.entrySet()); // returns hashMap entries
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		2) LinkedHashMap
		LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<>();
		linkedHashMap.put(101, "Java");
		linkedHashMap.put(102, "Selenium");
		linkedHashMap.put(103, "API");
		linkedHashMap.put(104, "Playwright");
		linkedHashMap.put(105, "API");
		System.out.println(linkedHashMap);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		3) Hashtable
		Hashtable<Integer, String> hashtable = new Hashtable<>();
		hashtable.put(101, "Java");
		hashtable.put(102, "Selenium");
//		hashtable.put(null, "API"); // NullPointerException
//		hashtable.put(103, null);   // NullPointerException
		System.out.println(hashtable);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		4) TreeMap
		TreeMap<Integer, String> treeMap = new TreeMap<>();
		treeMap.put(104, "Java");
		treeMap.put(102, "Selenium");
		treeMap.put(101, "API");
		treeMap.put(103, "Playwright");
//		treeMap.put(null, "Test"); // NullPointerException
		System.out.println(treeMap);

		System.out.println("First Key : " + treeMap.firstKey());
		System.out.println("Last Key : " + treeMap.lastKey());
	}
}