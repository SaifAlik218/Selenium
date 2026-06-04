package practice;

public class CreditCard implements Payment 
{
	String cardNumber;
	int cvv;
	double balance;
	boolean  isValid;
	boolean isPaid;
	CreditCard(String cardNumber,int cvv,double balance)
	{
		this.cardNumber = cardNumber;
		this.cvv = cvv;
		this.balance = balance;
	}
	public void validateDetails()
	{
		if(cardNumber.length() >= 16 && cvv >=100 && cvv<=999)
		{
			System.out.println("Valid Card");
			isValid = true;
		}
		else
		{
			System.out.println("Valid Card");
		}
	}
	public void processPayment(double amount) 
	{
		if (isValid) {
			if(balance >= amount)
			{
				balance = balance - amount;
				isPaid = true;
				System.out.println("Payment successful using Credit Card");
			}
			else
			{
				System.out.println("Insufficient balance");
			}
		}
		else
		{
			System.out.println("Invalid credit card");
		}
		
	}
	public void generateReceipt()
	{
		if(isPaid)
		{
			System.out.println("Receipt: Credit Card Payment SUCCESS");
		}
		else
			System.out.println("Receipt: Credit Card Payment FAILED");
	}
}
