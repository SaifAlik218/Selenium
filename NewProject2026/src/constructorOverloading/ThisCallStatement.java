package constructorOverloading;

public class ThisCallStatement {
	String car;
	int price;
	String color;

	ThisCallStatement() {

	}

	ThisCallStatement(String car) {
		this();//this call statement is used to call the other constructor for reusability of code
		this.car = car;

	}

	ThisCallStatement(String car, int price) {
		this(car);
		this.price = price;
	}

	ThisCallStatement(String car, int price, String color) {
		this(car, price);
		this.color = color;
	}

	public static void main(String[] args) {
		ThisCallStatement c1 = new ThisCallStatement("BMW", 120000, "Desert Brown");
		System.out.println("Brand:" + c1.car + " Price:" + c1.price + " Color:" + c1.color);

	}

}
