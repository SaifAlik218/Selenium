package exceptionHandling;

public class ThrowKeyword {

	public static void main(String[] args) {
		int a = 15, b = 10;
		if (a > b) {
			throw new ArithmeticException("Generated and thrown manually");// exception will be generated and thrown to calling method i.e JVM stops the execution returns fully qualified
		} else {
			System.out.println("No Exception");
		}

	}

}
