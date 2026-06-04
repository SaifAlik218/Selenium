package downcasting;

public class AnimalMain_1 {

	public static void main(String[] args) {
		Animal_1 a1 = new Dog_1();//---> Upcasting
		a1.walk();
		Dog_1 d1 = (Dog_1) a1;//---> Downcasting
		d1.sound();
//		d1.walk();
		
		Dog_1 d2 = (Dog_1) new Animal_1();//---> this line of code throws ClassCastExpection becuse directly
										  //new cannot downcast the parent to child without upcasting

	}

}
