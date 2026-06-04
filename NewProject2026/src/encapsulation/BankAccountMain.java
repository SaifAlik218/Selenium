package encapsulation;

public class BankAccountMain {

	public void accountDetails() {
		BankAccount b1 = new BankAccount();
		System.out.println("Bank account details");
		b1.setaccountHolderName("Saif");
		b1.setbal(200.0);
		System.out.println("Account Holder Name:" + b1.getaccountHolderName() + " AccountNo: " + b1.getaccountNo()
				+ " Balance:" + b1.getbal());
	}

	public static void main(String[] args) {
		BankAccountMain ba1 = new BankAccountMain();
		ba1.accountDetails();
	}

}
