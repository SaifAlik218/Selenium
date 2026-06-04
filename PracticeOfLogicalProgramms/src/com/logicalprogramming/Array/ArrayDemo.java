package com.logicalprogramming.Array;

import java.util.Scanner;

public class ArrayDemo {

	public static int [] printArray(int arr[]) {
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
			
		}
		return arr;
	}

	public static void main(String[] args) {
		Scanner ip = new Scanner(System.in);
		System.out.println("Enter size of array");
		int size = ip.nextInt();
		int[] arr = new int[size];
		for (int i = 0; i < arr.length; i++) {
			System.out.println("Enter array element");	
			arr[i] = ip.nextInt();
		}
		printArray(arr);
	}
}
