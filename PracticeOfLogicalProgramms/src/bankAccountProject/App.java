package bankAccountProject;

import bankAccountProject.*;

public class App {
	public static void main(String[] args) {
		BankService bank1 = new BankService();

		try {
			// Create account
			bank1.CreateAccount(new Account(10000.0, 98677, "SaifAli"));

			// deposit
			bank1.deposit(98677, 1000.0);

			// withdraw
			bank1.withdrawl(98677, 6000.0);

			// Check balance
			System.out.println("Balance: " + bank1.checkBalance(98677));
		} catch (Exception e) {
			System.out.println("Error:" + e.getMessage());
		}

		BankService bank2 = new BankService();

		try {
			bank2.CreateAccount(new Account(90000.0, 4322, "Meghana"));

			System.out.println("Account Details :" + bank2.checkUserDetails(4322));

			System.out.println("Balance:" + bank2.checkBalance(4322));

			bank2.withdrawl(4322, 100000.0);

		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}

	}

}
