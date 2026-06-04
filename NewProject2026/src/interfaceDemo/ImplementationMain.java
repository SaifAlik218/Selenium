package interfaceDemo;

public class ImplementationMain {

	public static void main(String[] args) {
		I1 i1 = new ImplementsClass(); //upcasted from I1 interface
		i1.display();
		I2 i2 = new ImplementsClass();//upcasted from I2 interface
		i2.display();

	}

}
