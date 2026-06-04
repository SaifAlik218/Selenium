package project;

public class PrimeNumber {
	public static boolean isPrime(int num) {
		int count = 0;
		if (num > 1) {
			for (int i = 2; i <= num; i++) {
				if (num % i == 0) {
					count++;
				}
			}
			if (count == 1) {
				return true;
			} else {
				return false;
			}
		}
		return false;
	}
}
