package com.oops.user;
class Parent1
{
	public Parent1 test(Parent1 p1) {
		return p1;
	}
}
class Child1 extends Parent1
{
	
	
}
class Child2 extends Parent1
{
	
	
}
public class ReturnObject {
	

	public static void main(String[] args) {
		Parent1 p1 = new Parent1();
		p1.test(new Parent1());
		Parent1 p2= new Child1();
		p1.test(new Child1());
		Parent1 p3=p1.test(new Child2());
		System.out.println(p1);
		System.out.println(p2);
		System.out.println(p3);
	}
}
