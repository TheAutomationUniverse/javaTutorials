package p016_InterviewQuestions;

import java.util.HashMap;
import java.util.Map;

public class C001_StringPrograms {

	public static void main(String[] args) {

//		6) Remove White Spaces
		String string6 = "Java Selenium Automation";
		String result = string6.replaceAll("\\s+", "");
		System.out.println("Original String: " + string6);
		System.out.println("Without White Spaces: " + result);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		7) Swap Two Strings
		String first = "Java";
		String second = "Python";
		System.out.println("Before Swapping:");
		System.out.println("First: " + first);
		System.out.println("Second: " + second);
		String temp = first;
		first = second;
		second = temp;
		System.out.println("After Swapping:");
		System.out.println("First: " + first);
		System.out.println("Second: " + second);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		8) Find Duplicate Characters
		String string8 = "Programming";
		Map<Character, Integer> characterCount = new HashMap<>();
		for (char ch : string8.toLowerCase().toCharArray()) {
			characterCount.put(ch, characterCount.getOrDefault(ch, 0) + 1);
		}
		System.out.println("Duplicate Characters:");
		for (Map.Entry<Character, Integer> entry : characterCount.entrySet()) {
			if (entry.getValue() > 1) {
				System.out.println(entry.getKey() + " = " + entry.getValue());
			}
		}
		System.out.println();
	}
}