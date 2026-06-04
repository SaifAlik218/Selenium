package practice;

public class UPIPayment implements Payment
{
	String upiId;
	int pin;
	boolean isValid;
	boolean isPaid;
	UPIPayment(String upiId,int pin)
	{
		this.upiId = upiId;
		this.pin = pin;
	}
	public void validateDetails()
	{
		if(upiId.contains("@") && pin == 1234)
		{
			isValid = true;
			System.out.println("Valid UPI Id");
		}
		else
			System.out.println("invalid UPI Id");
	}
	public void processPayment(double amount)
	{
		if(isValid)
		{
			if(amount <=10000.0)
			{
				System.out.println("UPI Payment is SUCCESSFUL");
				isPaid = true;
			}
			else
			{
				System.out.println("Insufficent balance");
			}
				
		}
		else
		{
			System.out.println("Invalid UPI ID");
		}
	}
	public void generateReceipt()
	{
		if(isPaid)
		{
			System.out.println("RECEIPT:UPI Payment SUCCESS ");
		}
		else
		{
			System.out.println("RECEIPT:UPI Payment FAILED ");
		}
	}

}
