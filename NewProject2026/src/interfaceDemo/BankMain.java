package interfaceDemo;

public class BankMain {

	public static void main(String[] args) {
		Bank b = new SavingsAccount(1500.0);
		Bank.rules();
		b.deposit(0.0);
	}

}
