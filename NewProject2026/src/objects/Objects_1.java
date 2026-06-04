package objects;

public class Objects_1 {
	String brand;
	int price;

	public static void main(String[] args) {
		Objects_1 obj1 = new Objects_1();
		obj1.brand = "VW";
		obj1.price = 120000;

		Objects_1 obj2 = new Objects_1();
		obj2.brand = "Skoda";
		obj2.price = 100000;

		System.out.println("Car 1 Details ");
		System.out.println("Brand " + obj1.brand);
		System.out.println("Price " + obj1.price);

		System.out.println("Car 2 Details ");
		System.out.println("Brand " + obj2.brand);
		System.out.println("Price " + obj2.price);

	}

}
