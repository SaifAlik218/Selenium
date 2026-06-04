package methods;

public class RupeeIntoDollar {

	public static void main(String[] args) 
	{
		System.out.println(rupeeIntoDollar(1300));
		

	}
	public static double rupeeIntoDollar(int rupee)
	{
		double exchangeValue = 90.70;
		double conversion = rupee / exchangeValue;
		return conversion;
	}

}
