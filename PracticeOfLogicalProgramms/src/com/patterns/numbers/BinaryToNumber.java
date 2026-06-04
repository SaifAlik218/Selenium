package com.patterns.numbers;

public class BinaryToNumber {

	public static void main(String[] args) {
		int sum =0;
		int k=1;
		String bi="1101";
		for(int i=bi.length()-1;i>=0;i--)
		{
			sum=sum+((bi.charAt(i)-48)*k);
			k=k*2;
		}
		System.out.println(sum);
	}

}
