package encapsulation;

public class Employee {

	private String name;
	private double salary;

	public String getname() {
		return name;

	}

	public double getsalary() {
		return salary;
	}

	public void setname(String name) {
		this.name = name;

	}

	public void setsalary(double salary)
	{
		 this.salary = salary;
	}
}
