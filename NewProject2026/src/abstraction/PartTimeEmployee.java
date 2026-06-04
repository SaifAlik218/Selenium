package abstraction;

public class PartTimeEmployee extends Employee {
	int hourlyWage;
	double hoursWorked;
	double salary;
	PartTimeEmployee(String name, String designation, int hourlyWage, double hoursWorked) {
		super(name, designation);
		this.hourlyWage = hourlyWage;
		this.hoursWorked = hoursWorked;
	}

	@Override
	public void calculateSalary() {
		salary = hourlyWage * hoursWorked;
		System.out.println(salary);
	}
}
