package bankAccountProject;

public class Account {
	private double balance;
	private int accountNumber;
	private String accountHolderName;

	public Account(double balance, int accountNumber, String accountHolderName) {
		this.balance = balance;
		this.accountHolderName = accountHolderName;
		this.accountNumber = accountNumber;
	}

	public double getBalance() {
		return balance;
	}

	public int getAccountNumber() {
		return accountNumber;
	}

	public String getAccountHolderName() {
		return accountHolderName;
	}

	public String getAccountDetails() {
		return "Name: " + accountHolderName + " Account Number " + accountNumber + " Balance " + balance;
	}

	public void deposit(double amount) throws InvalidAccountException {
		if (amount <= 0) {
			throw new InvalidAccountException("Amount must be greater than zero");
		}
		balance += amount;
	}

	public void withdrawl(double amount) throws Exception {
		if (amount > balance) {
			throw new InsufficientBalanceException("Insufficient balance");
		}
		balance -= amount;
	}

}
