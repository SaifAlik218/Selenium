package com.scanner.basic;
import java.util.Scanner;

public class Sum {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number n1");
		int n1=sc.nextInt();
		System.out.println("Enter the number n2");
		int n2=sc.nextInt();
		System.out.println("Sum:"+(n1+n2));
	}
}
