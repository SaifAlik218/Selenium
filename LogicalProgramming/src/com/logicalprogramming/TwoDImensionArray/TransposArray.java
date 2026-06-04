package com.logicalprogramming.TwoDImensionArray;

import java.util.Scanner;

public class TransposArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println();
		int row = sc.nextInt();
		int col = sc.nextInt();
		int temp = 0;
		int[][] arr = new int[row][col];
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				arr[i][j] = sc.nextInt();
				//to take input from user
			}
		}
		for (int i = 0; i < arr.length; i++) {
			for (int j = i; j < arr.length; j++) {
				temp = arr[i][j];
				arr[i][j] = arr[j][i];
				arr[j][i] = temp;
				//to swap the elements
			}
		}
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j] + " ");
				//to print the elements
			}
			System.out.println();
		}
	}

}
