package com.lib.exception;

import java.util.Scanner;

class InvalidEmailOrPasswordException extends Exception
{
	public InvalidEmailOrPasswordException(String msg)
	{
		super(msg);
	}
}
public class Login {
	public static void login(String email,String pwd)
	{
		String oldEmail = "saifalik218@gmail.com";
		String oldPwd = "123@abc";
		if(email.equalsIgnoreCase(oldEmail) && pwd.equalsIgnoreCase(oldPwd))
		{
			System.out.println("Login Successfully");
		}
		else
		{
			try {
				throw new InvalidEmailOrPasswordException("Invalid email or password");
				
			} catch (InvalidEmailOrPasswordException ie) 
			{
				ie.printStackTrace();	
			}
		}
	}
	public static void main(String[] args) 
	{
		Login l1 = new Login();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your email and password");
		l1.login(sc.nextLine(),sc.next());
	}

}
