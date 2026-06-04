package com.oops.logicalprogramming;

public class BaseExponent {

	public static void main(String[] args) {
		int base = 2;
		int expo = 3;
		int power = 1;
		for (int i = 1; i <= expo; i++) {
			power = power * base;
		}
		System.out.println(power);
	}
}
