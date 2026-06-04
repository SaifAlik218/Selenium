package com.oops.logicalprogramming;

public class NumberPalindrome {

	public static void main(String[] args) {
		int n =12321;
		int rem=0;
		int rev=0;
		int n1=n;
		while(n!=0)
		{
			rem=n%10;
			rev=(rev*10)+rem;
			n=n/10;
		}
		System.out.println(n1==rev?"Palindrome":"Not a palindrome");

	}

}
