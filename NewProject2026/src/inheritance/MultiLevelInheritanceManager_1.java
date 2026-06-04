package inheritance;

public class MultiLevelInheritanceManager_1 extends MultiLevelInheritanceEmployee_1 
{
	private String department = "QA";
	public String getDepartment()
	{
		return department;
	}
	public void displayManagerDetails()
	{
		System.out.println("I am a manager");
	}

}
