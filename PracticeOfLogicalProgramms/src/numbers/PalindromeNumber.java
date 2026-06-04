package numbers;

public class PalindromeNumber {

	public static void main(String[] args) {
		int n = 12021;
		int rem = 0, rev = 0, n1 = n;
		while (n != 0) {
			rem = n % 10;
			rev = (rev * 10) + rem;
			n = n / 10;
		}
		System.out.println(rev == n1 ? "Palindrome Num" : "Not a Palindrome Num");
	}
}
