package com.logicalprogramming.TwoDImensionArray;

import java.util.Scanner;

public class SumOfTwoDimensionalArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the rows and columns");
		int row = sc.nextInt();
		int col = sc.nextInt();
		int sum = 0;
		int[][] arr = new int[row][col];
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				arr[i][j] = sc.nextInt();
			}
		}
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
			 sum = sum+arr[i][j];
			}
		}
		System.out.println(sum);
	}

}
