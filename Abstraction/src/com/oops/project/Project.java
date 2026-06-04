package com.oops.project;
interface User
{
	public void changepin();
	public void transfer();
}
class ATM implements User
{
	@Override
	public void transfer() {
		System.out.println("Amount transferred sucessfully to Account no.101767131267");
	}
	@Override
	public void changepin() {
		
		
	}
}
class Web implements User
{
	@Override
	public void transfer() {
		System.out.println("Amount transferred successfully to Izam Khan");	
	}
	@Override
	public void changepin() {
		// TODO Auto-generated method stub
		
	}
}
class Service
{
	public User CreateObject(int pin)
	{
		if(pin==1234)
		{
			User u1=new ATM();
			return u1;
		}
		else {
			User u2=new Web();
			return u2;
		}
	}
	
}
public class Project {

	public static void main(String[] args) {
		Service s1=new Service();
		User u1=s1.CreateObject(1234);
		u1.transfer();
		User u2=s1.CreateObject(3213);
		u2.transfer();
	}
}
