package com.scanner.basic;

import java.util.Scanner;

public class Test {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter int value");
		int n=sc.nextInt();
		System.out.println("Enter string value");
		String s1=sc.next();
		String s=sc.nextLine();
		System.out.println("Int value:"+n);
		System.out.println("String value:"+s1);
	}
}
