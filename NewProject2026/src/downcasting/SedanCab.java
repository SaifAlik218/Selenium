package downcasting;

public class SedanCab extends Cab
{
	boolean luxuryInterior;
	SedanCab(String driverName,int fare,boolean luxuryInterior)
	{
		super(driverName,fare);
		this.luxuryInterior = luxuryInterior;
	}
	public void sedanFeature()
	{
		if(luxuryInterior == true)
		{
			System.out.println("Luxury Interior with comfortable seats "+luxuryInterior);
		}
		else 
		{
			System.out.println("Luxury Interior with has decent comfortable seats "+luxuryInterior);
		}
		
	}
}
