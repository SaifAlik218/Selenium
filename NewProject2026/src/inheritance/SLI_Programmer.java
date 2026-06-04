package inheritance;

public class SLI_Programmer extends SLI_Employee
{
	float bonus = 23000f;

	public static void main(String[] args) 
	{
		SLI_Programmer p1 = new SLI_Programmer();
		System.out.println("Salary of Programmer: "+ p1.salary);
		System.out.println("Bonus of Programmer: "+ p1.bonus);
		
		float totalSalary = p1.salary+p1.bonus;
		System.out.println("Total salary of employee: "+ totalSalary);
	}

}
