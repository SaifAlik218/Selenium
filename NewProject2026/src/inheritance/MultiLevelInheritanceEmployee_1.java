package inheritance;

public class MultiLevelInheritanceEmployee_1 extends MultiLevelInheritancePerson_1 
{
	private int empId = 123;
	
	public int getEmpId()
	{
		return empId;
	}
	public void displayEmployeeDetails()
	{
		System.out.println("I am a employee");
	}

}
