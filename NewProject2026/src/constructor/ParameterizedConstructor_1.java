package constructor;

public class ParameterizedConstructor_1 {
	String name;
	int salary;

	ParameterizedConstructor_1(String name, int salary) {
		this.name = name;//this keyword is used to point to the current object.
		this.salary = salary;
	}

	public void display() {
		System.out.println("Name:" + name + " Salary:" + salary);
	}

	public static void main(String[] args) {
		ParameterizedConstructor_1 p1 = new ParameterizedConstructor_1("Saif", 12000);
		p1.display();
		ParameterizedConstructor_1 p2 = new ParameterizedConstructor_1("Bina", 12200);
		p2.display();
	}
}
