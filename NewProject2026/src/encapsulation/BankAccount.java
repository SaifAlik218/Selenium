package encapsulation;

public class BankAccount {

	private String accountHolderName;
	private float accountNo;
	private double bal;

	public String getaccountHolderName() {
		return accountHolderName;
	}

	public float getaccountNo() {
		return accountNo;
	}

	public double getbal() {
		return bal;
	}

	public void setaccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}

	public void setbal(double bal) {
		this.bal = bal;
	}

}
