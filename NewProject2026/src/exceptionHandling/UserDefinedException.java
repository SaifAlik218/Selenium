package exceptionHandling;

public class UserDefinedException {
	public static void checkAge(int age) throws CheckedException
	{
		if(age < 18)
		{
			throw new CheckedException("User is not eligible");
		}
		else
		{
			System.out.println("User is eligible");
		}
	}

	public static void main(String[] args) {
		try {
		checkAge(13);
		}
		catch (CheckedException e) {
			System.out.println(e.getMessage() + " Exception Handled");
		}
	}

}
