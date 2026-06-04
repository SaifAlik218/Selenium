package com.logicalprogramming.String;

public class StringDemo {

	public static void main(String[] args) {
		String s1 = "Hello123@#$";
		int a=0,n=0,sc=0;
		for(int i=0;i<s1.length();i++)
		{
			char c = s1.charAt(i);
			if ((c>='A'&&c<='Z')||(c>='a'&&c<='z')) 
			{
				a++;
			} else if((c>='0'&&c<='9')) 
			{
				n++;
			}
			else
			{
				sc++;
			}
		}
		System.out.println("Alph:"+a+" Numeric:"+n+" Sc:"+sc);
	}
}
