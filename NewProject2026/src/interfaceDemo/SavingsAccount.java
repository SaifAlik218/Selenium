package interfaceDemo;

public class SavingsAccount implements Bank 
{
	double balance;
	SavingsAccount(double balance)
	{
		this.balance = balance;
	}
	
	public double deposit(double depositAmount)
	{
		if(balance < 1500.0)
		{
			System.out.println("Your balance is low");	
			return balance;
		}
		
		balance = balance + depositAmount;
		System.out.println("Deposited: "+ depositAmount);
		System.out.println("Current Balance: "+ balance);
		return balance;
	}
}
