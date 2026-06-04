package com.oops.logicalprogramming;

public class PatternAlpha {

	public static void main(String[] args) {
		char c = 'A';
		int n = 5;
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=n;j++)
			{
				if(i>=j)
				{
					c++;
					System.out.print(c+" ");
				}
				else
				{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
}
