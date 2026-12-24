package p016_InterviewQuestions;

import java.util.Arrays;

public class C003_AnagramString {
//	Anagram String - Anagram strings contain the same characters with the same frequency.

	public static void main(String[] args) {
//		a) By using Arrays.sort()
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
}