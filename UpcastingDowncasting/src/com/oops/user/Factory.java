package com.oops.user;
class User
{
	
}
class Customer extends User
{
	public void buyproduct()
	{
		System.out.println("Customer can buy");
	}
	public void cancelproduct()
	{
		System.out.println("Customer can cancel");
	}
}
class Employee extends User
{
	public void Addproduct()
	{
		System.out.println("Employee can add");
	}
	public void removeproduct()
	{
		System.out.println("Employee can remove");
	}
}
class Loginpage
{
	public User Login(User u1)//upcasting
	{
		if (u1 instanceof Customer) {
			return u1;
		}
		else
		{
			return u1;
		}
	}
}
public class Factory {

	public static void main(String[] args) {
		Loginpage lp = new Loginpage();
		Customer c1=(Customer)lp.Login(new Customer());
		c1.buyproduct();
		Employee e1=(Employee)lp.Login(new Employee());
		e1.removeproduct();
	}

}
