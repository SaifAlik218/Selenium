package decisionMakingStatements;

import java.util.Scanner;

public class CheckWhetherEnteredNumIsPositiveOrNegative {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("This program is used to check whether even or odd");
		System.out.println("Enter the int value");
		int num = sc.nextInt();
		if (num>= 0) {
			System.out.println("Enter value is Positive");

		} else {
			System.out.println("Enter value is Negative");

		}

	}
}
