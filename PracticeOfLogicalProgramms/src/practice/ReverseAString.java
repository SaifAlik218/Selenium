package practice;

public class ReverseAString {

	public static void main(String[] args) {
		String str = "Hello World";
		String[] arr = str.split(" ");
		String emptyString = "";
		// To traverse the words
		for (String words : arr) {
			String reverseWord = "";
			// to reverse the words
			for (int i = words.length() - 1; i >= 0; i--) {
				reverseWord += words.charAt(i);
			}
			emptyString += reverseWord + " ";
		}
		System.out.println("Reverse String: " + emptyString);
	}
}
