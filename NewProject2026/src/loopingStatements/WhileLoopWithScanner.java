package loopingStatements;

import java.util.Scanner;

public class WhileLoopWithScanner {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int num = sc.nextInt();
		System.out.println("Enter the start point");
		int start = sc.nextInt();
		while (start <= num) {
			System.out.println(start);
			start++;

		}

	}

}
