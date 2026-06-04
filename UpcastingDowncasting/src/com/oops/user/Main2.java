package com.oops.user;
class A
{
	public void test()
	{
		System.out.println("A class method");
	}
}
class B extends A
{
	public void test()
	{
		System.out.println("B class method");
	}
}
public class Main2 {

	public static void main(String[] args) {
		A a1 = new B();//Upcasting
		a1.test();
	}
}
