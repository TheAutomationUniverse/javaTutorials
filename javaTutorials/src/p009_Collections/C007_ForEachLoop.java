package p009_Collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class C007_ForEachLoop {

//	Q) Difference Between For Loop and For-Each Loop ?
//	A) For Loop
//		1) Support index-based access.
//		2) Supports Forward/Backward Traversal.
//	B) For-Each Loop
//		1) Doesn't support index-based access.
//		2) Support Forward Traversal Only.

	public static void main(String[] args) {

//		1) Array
		int[] number = { 10, 20, 30, 40, 50 };
		for (int value : number) {
			System.out.println(value);
		}
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		2) ArrayList
		List<String> arrayList = new ArrayList<>();
		arrayList.add("Java");
		arrayList.add("Selenium");
		arrayList.add("API");
		arrayList.add("Playwright");
		for (String value : arrayList) {
			System.out.println(value);
		}
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		3) Sum of Array Elements
		int sum = 0;
		for (int value : number) {
			sum = sum + value;
		}
		System.out.println("Sum: " + sum);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		4) HashMap
		Map<Integer, String> hashMap = new HashMap<>();
		hashMap.put(101, "Java");
		hashMap.put(102, "Selenium");
		hashMap.put(103, "API");
		for (Map.Entry<Integer, String> entry : hashMap.entrySet()) {
			System.out.println(entry.getKey() + " = " + entry.getValue());
		}
	}
}