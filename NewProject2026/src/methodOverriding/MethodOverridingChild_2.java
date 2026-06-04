package methodOverriding;

public class MethodOverridingChild_2 extends MethodOverriding_2
{
	String lastName;
	public MethodOverridingChild_2(String firstName, String lastName)
	{
		super(firstName);
		this.lastName = lastName;
	}
	public void Parent()
	{
		System.out.println("Child class:"+ lastName);
	}
	@Override
	public String Parent(String firstName)
	{
		System.out.println("Child Class constructor: "+ lastName);
		return lastName;
	}

}
