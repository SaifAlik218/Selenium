package com.lib.object;

public class Sample {
	public int hashCode()
	{
		return 100;
	}
	public String toString()
	{
		return "toString() is overriden in sample";
	}
	public boolean equals(Object ref)
	{
		return true;
	}
	public static void main(String[] args) {
		Sample s1 = new Sample();
		Sample s2 = new Sample();
		
		System.out.println("---------hashCode() of Sample class---------");
		System.out.println(s1);
		System.out.println(s2.hashCode());
		
		System.out.println("------------toString() of Sample class-------");
		System.out.println(s1);
		System.out.println(s2.toString());
		
		System.out.println("-------------equals(Object ref) of Sample class");
		System.out.println(s1.equals(s2));
		System.out.println(s1.getClass());
	}
}
