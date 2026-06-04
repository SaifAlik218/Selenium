package abstraction;

public class EmployeeMain {

	public static void main(String[] args) {
		Employee e1 = new FullTimeEmployee("Saif", "QA Engineer", 30000, 5000.0);
		e1.showDetails();
		e1.calculateSalary();
		System.out.println("------------------");
		Employee e2 = new PartTimeEmployee("Ram", "DevOps", 3500, 12.5);
		e2.showDetails();
		e2.calculateSalary();
	}
}
