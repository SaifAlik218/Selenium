package decisionMakingStatements;

import java.util.Scanner;

public class CheckLargestNumAmong3Nums {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("This program is used to check largest numbers among 3");
		System.out.println("Enter the a value");
		int a = sc.nextInt();
		System.out.println("Enter the b value");
		int b = sc.nextInt();
		System.out.println("Enter the c value");
		int c = sc.nextInt();
		if (a > b && a > c) {
			System.out.println(a + " a is largest");

		} else if (b > c) {
			System.out.println(b + " b is largest");
		} else {
			System.out.println(c + "c is largest");
		}
	}

}
