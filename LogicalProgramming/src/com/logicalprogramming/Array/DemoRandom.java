package com.logicalprogramming.Array;

public class DemoRandom {

	public static void main(String[] args) {
		String [] arr = {"red","black","blue","yellow","magenta","pink","white","brown"};
		int n =(int)(Math.random()*arr.length);
		System.out.println(arr[n]);
	}

}
