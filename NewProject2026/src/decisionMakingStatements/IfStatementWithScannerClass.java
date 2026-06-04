package decisionMakingStatements;

import java.util.*;

public class IfStatementWithScannerClass {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Take input from user");
		System.out.println("Enter the number");
		int i = sc.nextInt();
		if (i == 3) {
			System.out.println("Enter number is equal");
		}
	}

}
