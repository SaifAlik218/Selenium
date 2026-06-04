package com.logicalprogramming.String;

public class StringVowel {

	public static void main(String[] args) {
		String s1 = "saifALI";
		s1=s1.toLowerCase();
		int v = 0;
		for(int i =0;i<s1.length();i++)
		{
			char a =s1.charAt(i);
			if(a=='a'||a=='e'||a=='i'||a=='o'||a=='u')
			{
				v++;
			}
		}
		System.out.println("No. of vowels:"+v);
	}
}
