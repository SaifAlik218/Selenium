package interfaceDemo;

public class ImplementsClass implements I1, I2 {
	@Override
	public void display() {
		System.out.println("Overridden method of interface");
	}

}
