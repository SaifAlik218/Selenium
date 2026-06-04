package com.logicalprogramming.String;

public class StringCharManupaltion {

	public static void main(String[] args) {
		String s ="abc123@DEf";
		String ans="";
		for(int i=0;i<s.length();i++)
		{
			char c =s.charAt(i);
			if(c>='A'&&c<='Z')
			{
				c+=32;
			}
			else if(c>='a'&&c<='z')
			{
				c-=32;
			}
			ans=ans+c;
		}
		System.out.println(ans);
	}
}
