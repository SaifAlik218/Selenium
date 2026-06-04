package bankAccountProject;

import java.util.Map;

import bankAccountProject.Account;

import java.util.HashMap;

public class BankService {
	private Map<Integer, Account> accounts = new HashMap<>();

	// Create account
	public void CreateAccount(Account account)
	{
		accounts.put(account.getAccountNumber(),account);
	}
	//Get Account details
	public Account getAccount(int accNo)
	{
		return accounts.get(accNo);
	}
	//Deposit
	public void deposit(int accNo,double amount) throws Exception
	{
		Account acc = getAccount(accNo);
		acc.deposit(amount);
	}
	//Withdrawl
	public void withdrawl(int accNo,double amount)throws Exception
	{
		Account acc = getAccount(accNo);
		acc.withdrawl(amount);
	}
	//Check balance
	public double checkBalance(int accNo)
	{
		return accounts.get(accNo).getBalance();
	}
	//Check user details
	public String checkUserDetails(int accNo)
	{
		return accounts.get(accNo).getAccountDetails();
	}
}
