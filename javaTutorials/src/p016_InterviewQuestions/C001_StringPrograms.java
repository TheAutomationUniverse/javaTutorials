package p016_InterviewQuestions;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class C001_StringPrograms {

	public static void main(String[] args) {

//    	1) Reverse String
		String string1 = "Selenium";
		String reversedString = "";
//		a) By using for loop
		for (int i = string1.length() - 1; i >= 0; i--) {
			reversedString += string1.charAt(i);
		}
		System.out.println("Original String: " + string1);
		System.out.println("Reversed String: " + reversedString);
//		b) By using StringBuilder
		reversedString = new StringBuilder(string1).reverse().toString();
		System.out.println("Reversed String: " + reversedString);
//		c) By using StringBuffer
		reversedString = new StringBuffer(string1).reverse().toString();
		System.out.println("Reversed String: " + reversedString);
//		d) By using Recursion - Recursion means a method calls itself repeatedly until a stopping condition is reached.
		reversedString = reverseString(string1);
		System.out.println("Reversed String: " + reversedString);
		System.out.println();

//      ------------------------------------------------------------------------------------------------

//		2) Palindrome String - A String that reads the same forward and backward.
		String string2 = "Madam";
		String normalized = string2.toLowerCase();
//		a) By using StringBuilder
		String reversed = new StringBuilder(normalized).reverse().toString();
		if (normalized.equals(reversed)) {
			System.out.println(string2 + " is Palindrome");
		} else {
			System.out.println(string2 + " is Not Palindrome");
		}
//		b) By using Two Pointers
		int left = 0;
		int right = normalized.length() - 1;
		boolean isPalindrome = true;
		while (left < right) {
			if (normalized.charAt(left) != normalized.charAt(right)) {
				isPalindrome = false;
				break;
			}
			left++;
			right--;
		}
		if (isPalindrome) {
			System.out.println(string2 + " is Palindrome");
		} else {
			System.out.println(string2 + " is Not Palindrome");
		}
//		c) By using Recursion
		isPalindrome = checkPalindrome(normalized, 0, normalized.length() - 1);
		if (isPalindrome) {
			System.out.println(string2 + " is Palindrome");
		} else {
			System.out.println(string2 + " is Not Palindrome");
		}
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		3) Count Characters
		String string3 = "Java Automation";
//		a) Including spaces
		System.out.println("Total Characters Including Spaces: " + string3.length());
//		b) Excluding spaces
		String excludingSpaces = string3.replace(" ", "");
		System.out.println("Total Characters Excluding Spaces: " + excludingSpaces.length());
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		4) Count Words
		String string4 = "Java Selenium TestNG Playwright";
		String[] words = string4.trim().split("\\s+");
		System.out.println("Total Words: " + words.length);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		5) Count Vowels and Consonants
		String string5 = "Automation";
		int vowels = 0;
		int consonants = 0;
		for (char ch : string5.toLowerCase().toCharArray()) {
			if (ch >= 'a' && ch <= 'z') {
				if ("aeiou".indexOf(ch) >= 0) {
					vowels++;
				} else {
					consonants++;
				}
			}
		}
		System.out.println("Vowels: " + vowels);
		System.out.println("Consonants: " + consonants);
		System.out.println();

//		------------------------------------------------------------------------------------------------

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

//		------------------------------------------------------------------------------------------------

//		9) Reverse Words in a Sentence
		String string9 = "Java Selenium Automation";
		String[] sentenceWords = string9.split("\\s+");
		StringBuilder reversedSentence = new StringBuilder();
		for (int i = sentenceWords.length - 1; i >= 0; i--) {
			if (reversedSentence.length() > 0) {
				reversedSentence.append(" ");
			}
			reversedSentence.append(sentenceWords[i]);
		}
		System.out.println("Original Sentence: " + string9);
		System.out.println("Reversed Words: " + reversedSentence);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		10) Check Anagram Strings - Anagrams contain the same characters with the same frequency.
		String firstString = "listen";
		String secondString = "silent";
		char[] firstArray = firstString.toLowerCase().toCharArray();
		char[] secondArray = secondString.toLowerCase().toCharArray();
		Arrays.sort(firstArray);
		Arrays.sort(secondArray);
		if (Arrays.equals(firstArray, secondArray)) {
			System.out.println("Strings are Anagrams");
		} else {
			System.out.println("Strings are Not Anagrams");
		}
	}

	public static String reverseString(String str) {
		System.out.println("Calling: " + str);
		if (str.length() <= 1) {
			System.out.println("Base Condition: " + str);
			return str;
		}
		String result = reverseString(str.substring(1)) + str.charAt(0);
		System.out.println("Returning: " + result);
		return result;
	}

	public static boolean checkPalindrome(String str, int left, int right) {
		if (left >= right) {
			return true;
		}
		if (str.charAt(left) != str.charAt(right)) {
			return false;
		}
		return checkPalindrome(str, left + 1, right - 1);
	}
}