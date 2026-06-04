package com.oops.logicalprogramming;

public class PatternAlpha1 
{
	public static void main(String[] args) {
		char c = 'A';
		int n =5;
		for(char i='A';i<=n;i++)
		{
			for(int j=1;j<=n;j++)
			{
				if(i<=j)
				{
					System.out.print("  ");
				}
				else
				{
		
					System.out.print(c+" ");
				}
			}
			System.out.println();
		}
	}
}
