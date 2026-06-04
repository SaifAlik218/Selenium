package loopingStatements;

public class ForLoopCharacter_1 {

	public static void main(String[] args) {
		for (char ch = 'a'; ch <= 'e'; ch++) {
			char ch1 = ch;
			for (int i = 0; i < 3; i++) {
				System.out.print(ch1+ " ");
				ch1++;
			}
			System.out.println();
		}
		
		for (int i = 1; i <= 6 ; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print(i + j+ " ");
			}
			System.out.println();
		}

	}

}
