package relationships;

public class Branch 
{
	String manager_name;
	String ifsc_code;
	
	Branch(String manager_name,String ifsc_code)
	{
		this.manager_name = manager_name;
		this.ifsc_code = ifsc_code;
	}
	public void branchAttribute()
	{
		System.out.println("Manager Name:"+ manager_name+" ifsc code:"+ifsc_code);
	}
}
