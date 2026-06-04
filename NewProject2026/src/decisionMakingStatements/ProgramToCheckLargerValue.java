package decisionMakingStatements;

import java.util.Scanner;

public class ProgramToCheckLargerValue {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("This program is to check the larger value between 2 numbers");
		System.out.println("Enter a value");
		int a = sc.nextInt();
		System.out.println("Enter b value");
		int b = sc.nextInt();
		if (a>b) {
			System.out.println(a);
		} else {
			System.out.println(b);
		}

	}

}
