package com.oops.logicalprogramming;
public class Day1
{
	public static void main1(byte b,int x)
	{
		System.out.println("Byte method");
	}
	public static void main1(int x,int y)
	{
		System.out.println("int method");
	}

	public static void main(String[] args) 
	{
		main1(10,20);
		main1(10,30);
		main1(10,20);
		main1(10,20);
		main1((byte)10,20);
	}
}
