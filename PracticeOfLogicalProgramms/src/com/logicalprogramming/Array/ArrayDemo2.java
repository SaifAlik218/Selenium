package com.logicalprogramming.Array;

import java.util.Scanner;

public class ArrayDemo2 {
	public static int sum(int arr[])
	{
		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			sum +=arr[i];
		}
		return sum;
	}
	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array");
		int size = sc.nextInt();
		int[] arr = new int[size];
//		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			System.out.println("Enter array elements");
			arr[i]=sc.nextInt();
		}
//		
		int results = sum(arr);
		System.out.println("Sum of Array: "+ results);
	}
}
