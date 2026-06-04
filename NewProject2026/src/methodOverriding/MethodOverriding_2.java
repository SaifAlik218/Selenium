package methodOverriding;

public class MethodOverriding_2 
{
	String firstName;
	public MethodOverriding_2(String firstName)
	{
		this.firstName = firstName ;
	}
	public String Parent(String firstName)
	{
		System.out.println("Parent Class constructor: "+ firstName);
		return firstName;
	}
}
