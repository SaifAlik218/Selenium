package com.logicalprogramming.TwoDImensionArray;

import java.util.Scanner;

public class InputFromUser {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array");
		int row = sc.nextInt();
		int col = sc.nextInt();
		int[][] arr = new int[row][col];
		//Above line is creating an empty array and taking input from user
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				arr[i][j] = sc.nextInt();
			}
		}
		//Above line traversing the 2D array
		System.out.println("===================");
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j]+" ");
			}
			//above line is printing the data in matrix form
			System.out.println();
		}
	}

}
