package practice;

public class StringPalindrom {

	public static void main(String[] args) {
		String str = "madam";
		String str1 = str;
		String emptyString = "";
		String[] arr = str.split(" ");
		for (String rev : arr) {
			String reverseWords = "";
			for (int i = rev.length() - 1; i >= 0; i--) {
				reverseWords += rev.charAt(i);
			}
			emptyString += reverseWords;
		}
		System.out.println(str1.equals(emptyString) ? "String Palindrome" : "Not a String Palindrome");
	}
}
