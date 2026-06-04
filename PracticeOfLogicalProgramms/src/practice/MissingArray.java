package practice;

public class MissingArray {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 4, 5 };
		int sum1 = 0;
		int sum2 = 0;
		for (int i = 0; i < arr.length; i++) {
			sum1 += arr[i];
		}
		System.out.println("Sum of Array: " + sum1);
		for (int i = 1; i <= 5; i++) {
			sum2 += i;
		}
		System.out.println("Sum of range of element of an array: " + sum2);
		System.out.println("Missing element: " + (sum2 - sum1));
	}

}
