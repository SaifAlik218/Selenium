package com.logicalprogramming.Array;

import java.util.Scanner;

public class RockPaperScissor {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int Player1 = 0;
		int Player2 = 0;
		String[] arr= {"rock","paper","scissor"};
		System.out.println("=====RPS=====");
		System.out.println("Enter your target");
		int t = sc.nextInt();
		System.out.println("Start the game");
		while(true)
		{
			int rd =(int)(Math.random()*arr.length);
			String p1 = arr[rd];
			System.out.println("Enter the value:");
			String p2 = sc.next();
			System.out.println(p1+" "+p2);
			if((p1.equals("rock")&&p2.equals("scissor"))||(p1.equals("paper")&&p2.equals("rock"))||p1.equals("scissor")&&p2.equals("paper"))
			{
				System.out.println("Compuer won");
				Player1++;
			}
			else if((p2.equals("rock")&&p1.equals("scissor"))||(p2.equals("paper")&&p1.equals("rock"))||p2.equals("scissor")&&p1.equals("paper"))
			{
				System.out.println("Player won");
				Player2++;
			}
			else
			{
				System.out.println("Draw....!!!");
			}
			System.out.println("Computer:"+Player1 +" Player:"+Player2);
			if(Player1==t)
			{
				System.out.println("Computer won the match");
				break;
				
			}
			else if (Player2==t)
			{
				System.out.println("Player won the match");
				break;
			}			
		}

	}

}
