package exceptionHandling;

public class ExceptionPropagation {
	public static void test() {
		int a = 10 / 0;
		System.out.println(a);
	}

	public static void main(String[] args) {
		try {
			test();
		} catch (Exception e)

		{
			System.out.println(e);
		}

	}

}
