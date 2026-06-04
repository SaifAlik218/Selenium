package practice;

import java.util.Iterator;

public class Showroom {

	public static void main(String[] args) {
		Car[] cars = new Car[4];
		cars[0] = new Car("BMW", 40990.0, "Desert Brown", new Engine(7778, 33.9));
		cars[1] = new Car("Hyndai", 67901.0, "Neptune Blue ", new Engine(1922, 31.9));
		cars[2] = new Car("Maruti Suzuki", 31341.0, "Dark Grey", new Engine(8990, 31.1));
		cars[3] = new Car("Mazda", 32000.0, "Dark Grey", new Engine(8943, 33.9));

		int luxuryCars = 0;
		int budgetCars = 0;
		for (int i = 0; i < cars.length; i++) {
			if (cars[i].getPrice() > 35000.0) {
				System.out.println("Luxury Car");
				cars[i].displayCarDetails();
				luxuryCars++;
			} else {
				System.out.println("Budget Car");
				cars[i].displayCarDetails();
				budgetCars++;
			}
		}
		System.out.println("Count of luxuryCars:" + luxuryCars);
		System.out.println("Count of budgetCars:" + budgetCars);
	}

}
