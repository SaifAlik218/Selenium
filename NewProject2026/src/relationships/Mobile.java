package relationships;
//Aggregation relationship
public class Mobile // Independent class
{
	String brand;
	int price;
	String capacity;

	Sim sim;// Establish the connection/relationship

	Mobile(String brand, int price, String capacity) {
		this.brand = brand;
		this.price = price;
		this.capacity = capacity;
	}

	public void insertSim(Sim sim) // to initialize the object methods are used by passing ref
	{
		this.sim = sim;

	}

	public static void main(String[] args) {
		Mobile mobile = new Mobile("Apple", 34000, "3400mah");
		System.out.println("Brand:" + mobile.brand + " Price:" + mobile.price + " Capacity:" + mobile.capacity);
		mobile.insertSim(new Sim("Prepaid", 1234));
		System.out.println("Sim no:" + mobile.sim.simNo + " Sim type: " + mobile.sim.type);
	}

}
