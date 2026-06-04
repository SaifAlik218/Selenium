package test;

public class Divide {

	public static void main(String[] args) {
		try
		{
			int a = 10/0;
		}
		catch(Exception e)
		{
			System.out.println("Exception Handled");
		}
		System.out.println("Program continue");
	}

}
