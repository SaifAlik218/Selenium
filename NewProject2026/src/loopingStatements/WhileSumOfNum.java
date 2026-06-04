package loopingStatements;

import java.util.Scanner;

public class WhileSumOfNum {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int i = 1;
		System.out.println("Enter the end number");
		int num = sc.nextInt();
		int sum = 0;
		while (i <= num) 
		{
			if(i%2==0)
			{
				sum = sum + i;
				System.out.println(i);
			}
			i++;
			System.out.println(sum);
		}
		System.out.println(sum);
	}

}
