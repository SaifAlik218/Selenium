package arrays;

import java.util.Scanner;

public class ArrayWIthMethod {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean b[] = new boolean[3];
		System.out.println("Before accepting input");
		printArray(b);

		for (int i = 0; i < 3; i++) {
			System.out.println("Enter array inputs");
			b[i] = sc.nextBoolean();
		}
		System.out.println("After accepting input");
		printArray(b);
	}

	public static void printArray(boolean[] b) {
		for (int i = 0; i < 3; i++) {
			System.out.println(b[i]);
		}
	}
}
