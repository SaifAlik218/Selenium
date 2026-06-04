package com.logicalprogramming.TwoDImensionArray;

import java.util.Scanner;

public class DiagnalArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println();
		int row =sc.nextInt();
		int col =sc.nextInt();
		int [][]arr=new int[row][col];
		int sum=0,d1 = 0,d2 = 0;
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				arr[i][j]=sc.nextInt();//Taking input from user
			}
		}
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				sum=sum+arr[i][j];
				if(i==j)
				{
					d1=d1+arr[i][j];
				}
				if(i+j==arr.length-1)
				{
					d2=d2+arr[i][j];
				}
			}
		}
		System.out.println(sum);
		System.out.println(d1);
		System.out.println(d2);
	}

}
