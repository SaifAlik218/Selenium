package abstraction;

abstract class Employee {
	String name;
	String designation;

	Employee(String name, String designation) {
		this.name = name;
		this.designation = designation;
	}

	public abstract void calculateSalary();

	public void showDetails() {
		System.out.println("Employee Name: " + name);
		System.out.println("Employee Name: " + designation);
	}
}
