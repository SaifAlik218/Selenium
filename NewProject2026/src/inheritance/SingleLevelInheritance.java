package inheritance;

class Parent {
	int a = 10;

	public void displayParentClass() {
		System.out.println("Display Parent class properties");
	}
}

public class SingleLevelInheritance extends Parent {
	int b = 20;

	public void displayChildClass() {
		System.out.println("Display child class properties");
	}

	public static void main(String[] args) {

		SingleLevelInheritance s1 = new SingleLevelInheritance();
		s1.displayParentClass();
		System.out.println(s1.a);
		s1.displayChildClass();
		System.out.println(s1.b);
		
		Parent p1 = new Parent();
		p1.displayParentClass();
	}

}
