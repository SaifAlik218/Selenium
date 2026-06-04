package encapsulation;

public class EmployeeMain {

	public static void main(String[] args) {
		Employee e = new Employee();
		System.out.println(e.getname());
		System.out.println(e.getsalary());
		
		e.setname("Saif");
		e.setsalary(12000.0);
		
		System.out.println(e.getname());
		System.out.println(e.getsalary());

	}

}
