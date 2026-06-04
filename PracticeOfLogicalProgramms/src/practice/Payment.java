package practice;

public interface Payment 
{
	public void validateDetails();
	
	public void processPayment(double amount);
	
	public void generateReceipt();
}
