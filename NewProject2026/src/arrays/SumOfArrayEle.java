package arrays;

public class SumOfArrayEle {

	public static void main(String[] args) {
		int a[] = { 1, 2, 3, 4, 5 };
		int sum = 0;
		for (int i = 1; i <= a.length - 1; i++) {
			sum = a[i] + sum;
		}
		System.out.println(sum);
	}
}
