package practice;

public class BikeSLI extends VehicleSLI {
	int engineCC;

	BikeSLI(String brand, int speed, int engineCC) {
		super(brand, speed);
		this.engineCC = engineCC;
	}

	public void displayBikeDetails() {
		displayVehicleDetails();
		System.out.println("Engine cc:" + engineCC);
	}

	public static void main(String[] args) {

		int bike = 10;
		BikeSLI b1 = new BikeSLI("Triump", 200, 32);
		b1.displayBikeDetails();
		if(bike > 5);
		{
			System.out.println("hello");
		
	}
}
}