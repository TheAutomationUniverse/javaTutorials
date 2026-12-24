package p016_InterviewQuestions;

public class C005_CountCharactersWordsVowelsConsonants {

	public static void main(String[] args) {
//		1) Count Characters
		String string1 = "Java Automation";
//		a) Including spaces
		System.out.println("Total Characters Including Spaces: " + string1.length());

//		b) Excluding spaces
		String excludingSpaces = string1.replaceAll("\\s+", "");
		System.out.println("Total Characters Excluding Spaces: " + excludingSpaces.length());

//		c) By using for loop
		int characterCount = 0;
		for (int i = 0; i < string1.length(); i++) {
			if (string1.charAt(i) != ' ') {
				characterCount++;
			}
		}
		System.out.println("Total Characters Excluding Spaces: " + characterCount);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		2) Count Words
//		a) By using length
		String string2 = "Java Selenium TestNG Playwright";
		String[] words = string2.trim().split("\\s+");
		System.out.println("Total Words: " + words.length);

//		b) By using for loop
		int wordCount = 0;
		boolean insideWord = false;
		for (int i = 0; i < string2.length(); i++) {
			char ch = string2.charAt(i);
			if (Character.isWhitespace(ch)) {
				insideWord = false;
			} else if (!insideWord) {
				wordCount++;
				insideWord = true;
			}
		}
		System.out.println("Total Words: " + wordCount);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		3) Count Vowels and Consonants
		String string3 = "Automation";
//		a) By using indexOf
		int vowels = 0;
		int consonants = 0;
		for (char ch : string3.toLowerCase().toCharArray()) {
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

//		b) By using Java 8 Streams
		long vowelCount = string3.toLowerCase().chars().filter(ch -> "aeiou".indexOf(ch) >= 0).count();
		long consonantCount = string3.toLowerCase().chars().filter(ch -> ch >= 'a' && ch <= 'z')
				.filter(ch -> "aeiou".indexOf(ch) == -1).count();
		System.out.println("Vowels: " + vowelCount);
		System.out.println("Consonants: " + consonantCount);
	}
}