package project;

public class StringPalindrome {
	public static boolean Palindrome(String str) {
		String emptyString = "";
		boolean isPalidrome = true;
		for (int i = str.length() - 1; i >= 0; i--) {
			emptyString += str.charAt(i);
			if (emptyString.equals(str)) {
				isPalidrome = true;
			} else {
				isPalidrome = false;
			}
		}
		return isPalidrome;
	}
}
