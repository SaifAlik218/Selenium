package practice;

public class NetBanking implements Payment
{
	String userName;
	String password;
	int OTP;
	boolean isValid;
	boolean isPaid;
	NetBanking(String userName,String password,int OTP)
	{
		this.userName = userName;
		this.password = password;
		this.OTP = OTP;
	}
	public void validateDetails()
	{
		if(userName.equals("admin") && password.equals("1234"))
		{
			isValid = true;
			System.out.println("Login Successfully");
		}
		else
		{
			System.out.println("Login failed: Due to invalid credentials");
		}
		
	}
	public void processPayment(double amount)
	{
		if (isValid) 
		{
			if(OTP == 1234)
			{
				isPaid = true;
				System.out.println("Payment successful using Net Banking");
			}
			else
			{
				System.out.println("Payment failed : invalid OTP");
			}
			
		}
		else
		{
			System.out.println("Validation failed");
		}
		
	}
	public void generateReceipt()
	{
		if(isPaid)
		{
			System.out.println("RECEIPT: Payment Successfully");
		}
		else
		{
			System.out.println("RECEIPT: Payment failed");
		}
	}
}
