package p016_InterviewQuestions;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class C004_ReverseWordsOfSentence {

	public static void main(String[] args) {
		String string = "Java Selenium Automation";
		System.out.println("Original Words: " + string);
		String[] words = string.trim().split("\\s+");

//		a) By using StringBuilder
		StringBuilder reversedSentence = new StringBuilder();
		for (int i = words.length - 1; i >= 0; i--) {
			if (reversedSentence.length() > 0) {
				reversedSentence.append(" ");
			}
			reversedSentence.append(words[i]);
		}
		System.out.println("Reversed Words: " + reversedSentence);

//		------------------------------------------------------------------------------------------------

//		b) By using Collections.reverse()
		List<String> wordList = Arrays.asList(words);
		Collections.reverse(wordList);
		String result = String.join(" ", wordList);
		System.out.println("Reversed Words: " + result);
	}
}