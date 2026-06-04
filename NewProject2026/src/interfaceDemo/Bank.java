package interfaceDemo;

public interface Bank {
	public static final int minBal = 1500;

	public abstract double deposit(double depositAmount);

	public static void rules() {
		System.out.println("Bank rules: Minimum balance should be: " + minBal);
	}

}
