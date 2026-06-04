package downcasting;

public class PremiumCab extends Cab
{
	boolean acAvailable;
	PremiumCab(String driverName, int fare,boolean acAvailable)
	{
		super(driverName,fare);
		this.acAvailable = acAvailable;
	}
	public void premiumCabFeature()
	{
		System.out.println("AC available: "+ acAvailable);
	}
}
