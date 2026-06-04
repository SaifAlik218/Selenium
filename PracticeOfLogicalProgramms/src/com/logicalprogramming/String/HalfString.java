package com.logicalprogramming.String;

public class HalfString {

	public static void main(String[] args) {
		String s= "Jspiders";
		for(int i=s.length()/2-1;i>=0;i--)
		{
			System.out.print(s.charAt(i));
		}
		for(int i=s.length()/2;i<s.length();i++)
		{
			System.out.print(s.charAt(i));
		}
	}

}
