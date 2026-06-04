package loopingStatements;

public class WhileSumOfEvenNumbers {

	public static void main(String[] args) {
		int i = 1;
		int sum = 0;
		int num = 6;
		while (i <= num) {
			if (i % 2 == 0) {
				sum = sum + i;
//				System.out.println(i);
			}
			i++;
//			System.out.println("Sum : " + sum);
		}
		System.out.println("Sum : " + sum);
	}
}
