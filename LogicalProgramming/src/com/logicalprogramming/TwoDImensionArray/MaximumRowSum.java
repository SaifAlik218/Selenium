package com.logicalprogramming.TwoDImensionArray;

public class MaximumRowSum {

	public static void main(String[] args) {
		int[][]arr= {{1,2,6,7},{8,1,2,2},{6,5,3,4},{1,3,4,5}};
		int maxSum=0;
		int maxRow=0;
		for(int i=0;i<arr.length;i++)
		{
			int sum=0;
			for(int j=0;j<arr[i].length;j++)
			{
				sum=sum+arr[i][j];
			}
			if(sum>maxSum)
			{
				maxSum=sum;
				maxRow=i;
			}
		}
		
		System.out.println("Total sum is: "+maxSum+" Max no. of row is: "+maxRow);
	}

}
