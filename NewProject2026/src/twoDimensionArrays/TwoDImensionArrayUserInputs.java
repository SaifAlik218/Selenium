package twoDimensionArrays;

import java.util.*;

public class TwoDImensionArrayUserInputs {

	public static void main(String[] args) {
		int[][] arr = createArray();
		storeArray(arr);
		printArray(arr);
	}
	public static int[][] createArray() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the row size");
		int row = sc.nextInt();
		System.out.println("Enter the column size");
		int col = sc.nextInt();
		int arr[][] = new int[row][col];

		return arr;
	}

	public static int[][] storeArray(int arr[][]) {
		Scanner sc = new Scanner(System.in);
		for (int i = 0; i < arr.length; i++) {
//			System.out.println(i + " " + "Enter row value");
			for (int j = 0; j < arr.length; j++) {
				System.out.println("Row of:"+ i +" Column of:"+ j + " " + "Enter column value");
				arr[i][j] = sc.nextInt();
			}
		}
		return arr;
	}

	public static int[][] printArray(int arr[][]) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
		return arr;
	}

}
