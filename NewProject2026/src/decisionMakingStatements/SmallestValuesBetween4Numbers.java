package decisionMakingStatements;

import java.util.Scanner;

public class SmallestValuesBetween4Numbers {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("This program is to check the smallest value between 4 numbers");
		System.out.println("Enter a value");
		int a = sc.nextInt();
		System.out.println("Enter b value");
		int b = sc.nextInt();
		System.out.println("Enter c value");
		int c = sc.nextInt();
		System.out.println("Enter d value");
		int d = sc.nextInt();
		if (a < b && a < c && a < d) {
			System.out.println(a);
		} else if (b < d && b < c) {
			System.out.println(b);
		} else if (c < d) {
			System.out.println(c);
		} else {
			System.out.println(d);
		}
	}
}
