package arrays;

import java.util.Scanner;

public class ArrayWithMethods_1 {

	public static void main(String[] args) {
		int[] a = createArray();
		printArray(a);
		storeArray(a);
		printArray(a);
	}

	public static int[] createArray() {
		int[] a = new int[5];
		return a;
	}

	public static int[] storeArray(int[] a) {
		Scanner sc = new Scanner(System.in);
		for (int i = 0; i < a.length; i++) {
			System.out.println("Enter the array element");
			a[i] = sc.nextInt();
		}
		return a;
	}

	public static int[] printArray(int[] a1) {
		System.out.println("Array elements");
		for (int i = 0; i < a1.length; i++) {
			System.out.println(a1[i]);
		}
		return a1;
	}

}
