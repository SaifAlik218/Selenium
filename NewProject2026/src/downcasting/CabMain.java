package downcasting;

public class CabMain {

	public static void main(String[] args) {
		Cab c;//generalizatiion
		c = new PremiumCab("Suresh", 190, true);
		c.bookCab();
		c.cabDetails();
		PremiumCab p1 = (PremiumCab)c;
		p1.premiumCabFeature();
		c = new SedanCab("Davinder", 90, false);
		c.bookCab();
		c.cabDetails();
		SedanCab s1 = (SedanCab)c;
		s1.sedanFeature();
	}

}
