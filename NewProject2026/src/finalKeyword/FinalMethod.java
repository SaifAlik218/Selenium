package finalKeyword;

public class FinalMethod 
{
	public final void display()
	{
		System.out.println("Final method");
	}

}
class FinalMethod_1 extends FinalMethod
{	
	@Override
	public final void display()
	{
		
	}
}
