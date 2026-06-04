package decisionMakingStatements;

import java.util.Scanner;

public class SwitchCaseTimeTable {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the day");
		String day = sc.nextLine();
		switch (day) {
		case "sunday": {

			System.out.println("Holiday");
			break;
		}
		case "monday": {

			System.out.println("Basket Ball");
			break;
		}
		case "tuesday": {

			System.out.println("Volley Ball");
			break;
		}
		case "wednesday": {

			System.out.println("Cricket");
			break;
		}
		case "thursday": {

			System.out.println("Carrom");
			break;
		}
		case "friday": {

			System.out.println("Foot Ball");
			break;
		}
		case "saturday": {

			System.out.println("Any games full hoolo");
			break;
		}
		default:
			System.out.println("Days paata nahi kya ghughu");
		}

	}
}
