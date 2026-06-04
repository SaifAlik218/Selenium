package practice;

public class NumberPalindrome {

	public static void main(String[] args) {
		int num = 2001;
		int num1 = num;
		int rev = 0;
		while (num != 0) {
			rev = rev * 10 + num % 10;
			num = num / 10;
		}
		System.out.println(num1 == rev ? "Number palidrome" : "Not a palindrome");
	}

}
