package test;

public class Employee {
	String name;
	int id;
	public Employee(String name,int id) {
		this.name = name;
		this.id = id;
	}
	@Override
	public String toString()
	{
		return "Employee name: " + name + " id: " + id;
	}
	public static void main(String[] args) {
		Employee e1 = new Employee("Saif", 123);
		System.out.println(e1);
		Employee e2 = new Employee("Pooja", 124);
		System.out.println(e2);
	}

}
