package com.logicalprogramming.String;

public class StringNumeric {

	public static void main(String[] args) {
		String s1 = "123Abc@!";
		int sum=0;
		for(int i=0;i<s1.length();i++)
		{
			char c=s1.charAt(i);
		if(c>='0' &&c<='9')
		{
			sum=sum+(c-48);
		}
		}
		System.out.println(sum);
	}
}
