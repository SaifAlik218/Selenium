package com.scanner.basic;

import java.util.Scanner;

public class SImpleCalci {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("==========Simple calci============");
		System.out.println("Menu");
		System.out.println("1.Add\n2.Sub\n3.Mul\n4.Div\n5.Mod");
		System.out.println("Enter your option");
		int op = sc.nextInt();
		int n1 = 0;
		int n2 = 0;
		if (op >= 1 && op <= 5) {
			System.out.println("enter the value of n1");
			n1 = sc.nextInt();
			System.out.println("Enter the value of n2");
			n2 = sc.nextInt();
		}
		op = cal(op, n1, n2);
	}

	public static int cal(int op, int n1, int n2) {
		switch (op) {
		case 1:
			System.out.println("Add:" + (n1 + n2));
			break;
		case 2:
			System.out.println("Sub:" + (n1 - n2));
			break;
		case 3:
			System.out.println("Mul:" + (n1 * n2));
			break;
		case 4:
			System.out.println("Div:" + (n1 / n2));
			break;
		case 5:
			System.out.println("Mod:" + (n1 % n2));
			break;
		default:
			System.out.println("Invalid selection");
		}
		System.out.println("Thank You");
		return op;
	}

}
