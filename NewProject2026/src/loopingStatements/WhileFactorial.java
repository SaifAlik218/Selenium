package loopingStatements;

public class WhileFactorial {

	public static void main(String[] args) {
		int i = 1;
		int num = 6;
		while (i <= num) {
			if (num % i == 0) {
				System.out.println("Factors of "+ num+ ": " + i);
			}
			i++;
		}

	}

}
