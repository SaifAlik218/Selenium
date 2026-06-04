package practice;

public class EmployeeInheritance {
	private int empId;
	private String name;
	private double salary;

	EmployeeInheritance(int empId, String name, double salary) {
		this.empId = empId;
		this.name = name;
		this.salary = salary;
	}

	public int getEmpId() {
		return empId;
	}

	public String getName() {
		return name;
	}

	public double getSalary() {
		return salary;
	}

	public void displayEmployeeDetails() {
		System.out.println("Employee Id:" + empId + " Name:" + name + " Salary:" + salary);
	}
}
