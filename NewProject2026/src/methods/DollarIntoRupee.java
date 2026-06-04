package methods;

public class DollarIntoRupee {

	public static void main(String[] args) {
		System.out.println(dollarIntoRupee(1));

	}
	public static double dollarIntoRupee(int USD)
	{
		double exchangeValue = 90.70;
		double conversion = USD * exchangeValue;
		return conversion;
	}

}
