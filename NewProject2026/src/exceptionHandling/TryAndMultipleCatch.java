package exceptionHandling;

public class TryAndMultipleCatch {

	public static void main(String[] args) {
		try {
			int a = 10 / 0;
		} catch (ArithmeticException ae) {
			System.out.println(ae + " Exception Handled");
		} catch (NullPointerException npe) {
			System.out.println(npe + "Exception Handled");
		} catch (ArrayIndexOutOfBoundsException aiobe) {
			System.out.println(aiobe + "Exception Handled");
		} catch (Exception e) {
			System.out.println(e + "Exception Handled");
		}
	}

}
