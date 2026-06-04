package decisionMakingStatements;
import java.util.*;

public class IfElseStatementWithScannerClass {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Voter Eligibity");
		System.out.println("Please enter your age");
		int age = sc.nextInt();
		if (age >= 18)
		{
			System.out.println("Your are eligible for voting");
		}
		else
		{
			System.out.println("Your not eligible");
		}
		

	}

}
