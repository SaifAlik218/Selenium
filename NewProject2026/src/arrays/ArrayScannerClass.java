package arrays;

import java.util.Scanner;

public class ArrayScannerClass {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean arr[] = new boolean[3];
		for (int i = 0; i < 3; i++) {
			System.out.println("Enter boolean value for 3 arrays");
			arr[i] = sc.nextBoolean();
		}
		for (int i = 0; i < 3; i++) {
			System.out.println(arr[i]);
		}
	}
}
