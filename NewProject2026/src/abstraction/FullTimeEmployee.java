package abstraction;

public class FullTimeEmployee extends Employee
{
	int fixedSalary;
	double bonus;
	double salary;
	FullTimeEmployee(String name, String designation,int fixedSalary,double bonus)
	{
		super(name,designation);
		this.fixedSalary = fixedSalary;
		this.bonus = bonus;
	}
	
	@Override
	public void calculateSalary()
	{
		salary = fixedSalary + bonus;
		System.out.println(salary);
	}
}
