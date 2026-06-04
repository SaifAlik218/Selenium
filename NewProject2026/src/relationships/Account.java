package relationships;

public class Account {
	String account_holder_name;
	int account_number;
	double balance;

	Branch branch;

	Account(String account_holder_name, int account_number, double balance) {
		this.account_holder_name = account_holder_name;
		this.account_number = account_number;
		this.balance = balance;
	}

	public void accountDetails() {
		System.out.println("Account Holder Name:" + account_holder_name + " Account number:" + account_number
				+ " balance:" + balance);
		branch.branchAttribute();
	}

	public void createBranch(Branch branch) {
		this.branch = branch;
	}

	public static void main(String[] args) {
		Account acc = new Account("Saif", 12674744, 5667.0);
		acc.createBranch(new Branch("Prasant Reddy", "SBIN07878"));
		acc.accountDetails();
	}
}
