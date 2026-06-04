package com.oops.user;
class Parent
{
	int a = 100;
}
class Son extends Parent
{
	int s = 900;
}
public class Main1 {

	public static void main(String[] args) {
		Parent p1 = new Son();//upcasting
		System.out.println(p1.a);
		
		Son s1 = (Son)p1;
		System.out.println(s1.a);
		System.out.println(s1.s);
	}
}
