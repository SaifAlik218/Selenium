package decisionMakingStatements;

import java.util.*;

public class ElseIfLadderStatement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(
				"Enter two values to check the condition whether number is equal "
				+ "or greater than or less than");
		System.out.println("Enter a value");
		int a = sc.nextInt();
		System.out.println("Enter b value");
		int b = sc.nextInt();
		if (a == b) 
		{
			System.out.println("both the values are equal");
			
		} else if (a > b) 
		{
			System.out.println(a+ " a is greater than b");
			
		}
		else
		{
			System.out.println(b + " b is greater than a");
		}
	}

}
