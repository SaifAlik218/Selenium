package practice;

public class DeveloperInheritance extends EmployeeInheritance {
	String programmingLanguage;

	DeveloperInheritance(int empId, String name, double salary, String programmingLanguage) {
		super(empId, name, salary);
		this.programmingLanguage = programmingLanguage;
	}

	public void displayDeveloperDetails() {
		displayEmployeeDetails();
		System.out.println("This developer uses " + programmingLanguage);
	}
	

	public static void main(String[] args) {
		DeveloperInheritance[] d1 = new DeveloperInheritance[4];
		d1[0] = new DeveloperInheritance(100, "Saif", 1200.0, "Java");
		d1[1] = new DeveloperInheritance(101, "Devesh", 1100.0, "Ruby");
		d1[2] = new DeveloperInheritance(102, "Aurwa", 1150.0, "php");
		d1[3] = new DeveloperInheritance(103, "Pooja", 1230.0, "Python");
		int highSalary = 0;
		int mediumSalary = 0;
		int lowSalary = 0;
		for (int i = 0; i < d1.length; i++)

		{
			double salary = d1[i].getSalary();
			if (salary >= 1200.0) {
				System.out.println("High Salary");
				d1[i].displayDeveloperDetails();
				System.out.println("---------------");
				highSalary++;

			} else if (salary >= 1150.0) {
				System.out.println("Medium Salary");
				d1[i].displayDeveloperDetails();
				System.out.println("---------------");
				mediumSalary++;
			} else {
				System.out.println("low Salary");
				d1[i].displayDeveloperDetails();
				System.out.println("---------------");
				lowSalary++;
			}
		}
		System.out.println("High Paid Salary:" + highSalary);
		System.out.println("Medium Paid Salary:" + mediumSalary);
		System.out.println("Low Paid Salary:" + lowSalary);
	}

}
