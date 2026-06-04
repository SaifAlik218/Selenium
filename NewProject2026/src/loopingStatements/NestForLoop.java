package loopingStatements;

public class NestForLoop {

	public static void main(String[] args) {
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				System.out.print(j + ",");

			}
			System.out.println();
		}
		System.out.println("Characters");
		for (char ch = 'a'; ch <= 'c'; ch++) {
			for (char ch1 = 'a'; ch1 <= 'c'; ch1++) {

				System.out.print(ch1 + " ");
			}
			System.out.println();
		}

	}

}
