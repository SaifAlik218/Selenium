package com.logicalprogramming.String;

public class SortingOfString {
	static void sort(char []arr)
	{
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]>arr[j])
				{
					char Swap=arr[i];
					arr[i]=arr[j];
					arr[j]=Swap;
				}
			}
		}
	}

	public static void main(String[] args) {
		String s ="apple";
		char[]arr=s.toCharArray();
		sort(arr);
		String ans = new String(arr);
		System.out.println(ans);
	}
}
