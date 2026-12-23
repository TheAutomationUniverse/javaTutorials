package p016_InterviewQuestions;

public class C002_PalindromeString {
//	Palindrome String - A String that reads the same forward and backward.

	public static void main(String[] args) {
		String string = "Madam";
		String normalized = string.toLowerCase();

//		a) By using StringBuilder
		String reversed = new StringBuilder(normalized).reverse().toString();
		if (normalized.equals(reversed)) {
			System.out.println(string + " is Palindrome");
		} else {
			System.out.println(string + " is Not Palindrome");
		}
		System.out.println();

//		------------------------------------------------------------------------------------------------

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
			System.out.println(string + " is Palindrome");
		} else {
			System.out.println(string + " is Not Palindrome");
		}
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		c) By using Recursion
		isPalindrome = checkPalindrome(normalized, 0, normalized.length() - 1);
		if (isPalindrome) {
			System.out.println(string + " is Palindrome");
		} else {
			System.out.println(string + " is Not Palindrome");
		}
	}

	private static boolean checkPalindrome(String str, int left, int right) {
		if (left >= right) {
			return true;
		}
		if (str.charAt(left) != str.charAt(right)) {
			return false;
		}
		return checkPalindrome(str, left + 1, right - 1);
	}
}