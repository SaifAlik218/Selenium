package exceptionHandling;

public class TryAndCatchBlockWithParentClass {

	public static void main(String[] args) {
		try {
			int[] arr = new int[5];
			System.out.println(arr[6]);
		} catch (Exception e) {
			System.out.println(e + " Exception Handled");
		}
	}

}
