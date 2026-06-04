package com.logicalprogramming.Array;

public class SwappingOfArray {

	public static void main(String[] args) {
		int[]arr= {1,9,3,5,0,8};
		int Swap=0;
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]>arr[j])
				{
					Swap=arr[i];
					arr[i]=arr[j];
					arr[j]=Swap;
				}
			}	
		}
		for(int i=0;i<arr.length;i++)
		{
			System.out.print(arr[i]+" ");
		}
	}
}
