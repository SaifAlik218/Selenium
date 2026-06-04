package practice;

public class VehicleSLI {
	String brand;
	int speed;

	VehicleSLI(String brand, int speed) {
		this.brand = brand;
		this.speed = speed;
	}

	public void displayVehicleDetails() {
		System.out.println("Brand:" + brand + " Speed:" + speed);

	}
}
