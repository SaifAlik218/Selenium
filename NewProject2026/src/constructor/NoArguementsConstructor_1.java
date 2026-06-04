package constructor;

public class NoArguementsConstructor_1 {
	String accountType;
	double bal;

	NoArguementsConstructor_1() {
		accountType = "savings";
		bal = 1000.0;
	}

	public void display() {
		System.out.println("AccountType:" + accountType + " " + "AccountBal: " + bal);
	}

	public static void main(String[] args) {

		NoArguementsConstructor_1 n1 = new NoArguementsConstructor_1();
		n1.accountType = "Recurring deposit acc";
		n1.bal = 10000.0;
		n1.display();
		NoArguementsConstructor_1 n2 = new NoArguementsConstructor_1();
		n2.display();
	}

}
