package practice;


public class ReverseStringWithStringBuilder {

	public static void main(String[] args) {
		String str = "I love Selenium";
		String[] arr = str.split(" ");
		String reverse = "";
		for (String iterate : arr) {
			String reverseWord = "";
			for (int i = iterate.length() - 1; i >= 0; i--) {
				reverseWord += iterate.charAt(i);
			}
			reverse += reverseWord +" ";
		}
		System.out.println(reverse);
	}
}
