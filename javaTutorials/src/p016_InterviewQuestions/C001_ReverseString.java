package p016_InterviewQuestions;

public class C001_ReverseString {

	public static void main(String[] args) {
		String string = "Selenium";
		String reversedString = "";

//		a) By using for loop
		for (int i = string.length() - 1; i >= 0; i--) {
			reversedString += string.charAt(i);
		}
		System.out.println("Reversed String: " + reversedString);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		b) By using StringBuilder
		reversedString = new StringBuilder(string).reverse().toString();
		System.out.println("Reversed String: " + reversedString);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		c) By using StringBuffer
		reversedString = new StringBuffer(string).reverse().toString();
		System.out.println("Reversed String: " + reversedString);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		d) By using Recursion - Recursion means a method calls itself repeatedly until a stopping condition is reached.
		reversedString = reverseString(string);
		System.out.println("Reversed String: " + reversedString);
	}

	private static String reverseString(String str) {
		System.out.println("Calling: " + str);
		if (str.length() <= 1) {
			System.out.println("Base Condition: " + str);
			return str;
		}
		String result = reverseString(str.substring(1)) + str.charAt(0);
		System.out.println("Returning: " + result);
		return result;
	}
}