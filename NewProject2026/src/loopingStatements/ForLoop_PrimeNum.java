package loopingStatements;

import java.util.Scanner;

public class ForLoop_PrimeNum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number you want to find prime of");
		int num = sc.nextInt();
//		int num = 12;
		boolean flag = true;
		if (num <= 1) {
			flag = false;
		} else {
			for (int i = 2; i < num; i++) {
				if (num % i == 0) {
					flag = false;
					break;
				}
			}
		}
		if (flag == true) {
			System.out.println("Prime number");
		} else {
			System.out.println("Not a Prime number");
		}
	}
}
