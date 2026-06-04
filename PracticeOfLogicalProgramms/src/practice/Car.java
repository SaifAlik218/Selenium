package practice;

//Encapsulation
public class Car {
	private String brand;
	private double price;
	private String color;

	Engine engine;
	Object obj;
	Car(String brand, double price, String color, Engine engine) {
		this.brand = brand;
		this.price = price;
		this.color = color;
		this.engine = engine;
	}

	public String getBrand() {
		return brand;
	}

	public double getPrice() {
		return price;
	}

	public String getColor() {
		return color;
	}

	public void displayCarDetails() {
		System.out.println("Brand: " + brand + " Price:" + price + " color:" + color);
		engine.displayEngineDetails();
	}
}
