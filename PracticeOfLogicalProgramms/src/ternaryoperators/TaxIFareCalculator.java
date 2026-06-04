package ternaryoperators;

public class TaxIFareCalculator {
	static double calculatorFare(double distance)
	{
		double fare =0;
		if(distance<=2)
		{
			fare =30;
		}
		else if(distance>=2 && distance<=5)
		{
			fare = distance * 15;
		}
		else if(distance>=6 && distance<=12)
		{
			fare = distance * 20;
		}
		else if(distance>=13 && distance<=18)
		{
			fare = distance * 25;
		}
		else
		{
			distance+=19;
		}
		return fare;
	}

	public static void main(String[] args) 
	{
		int fare =0;
		System.out.println("Total distance"+calculatorFare(19)+"Total fare"+ fare);

	}

}
