package downcasting;

public class Cab {
	String driverName;
	int fare;

	Cab(String driverName, int fare) {
		this.driverName = driverName;
		this.fare = fare;
	}
	public void bookCab()
	{
		System.out.println("Booked cab successfully");
	}
	public void cabDetails()
	{
		System.out.println("Driver Name: "+ driverName);
		System.out.println("fare: "+ fare);		
	}
}
