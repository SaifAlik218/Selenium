package com.lib.object;

public class Signup {
	String name; 
	String email;
	String pwd;
	
	public Signup(String name, String email, String pwd) {
		this.name = name;
		for (int i = 0; i <=email.length()-1; i++) 
		{
			if (email.charAt(i)=='@') {
				this.email = email;	
			}		
		}
		if (this.email.equals(null)) {
			System.err.println("Invalid email address");	
		}
		if (pwd.length()>=7 && pwd.length()<=15) 
		{
			this.pwd=pwd;
			
		} else {
			System.err.println("Weak password. Password should be in range of 7-15 characters");
		}
		if(this.name!=null && this.email!=null && this.pwd!=null)
		{
			System.out.println("Signup Successfully");
		}		
	}
	public static void main(String[] args) 
	{
		Signup s1 = new Signup("SaifAli", "saifalik218@gmail.com","123@abc");	
	}
}
