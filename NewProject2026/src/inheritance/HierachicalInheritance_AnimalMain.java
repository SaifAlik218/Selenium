package inheritance;

public class HierachicalInheritance_AnimalMain {

	public static void main(String[] args) {
		Dog d = new Dog();
		d.bark();
		d.eat();
		
		HierachicalInheritance_Bird b = new HierachicalInheritance_Bird();
		b.fly();
		b.eat();
	}

}
