package loopingStatements;

public class ForLoopCharacter_2 {

	public static void main(String[] args) {
		for (char ch = 'a'; ch <= 'e'; ch++) {
			char ch1 = ch;
			for (int i = 1; i <= 3; i++) {
				System.out.print(ch1+ " ");
				ch1+=2;
			}
			System.out.println();
		}
	}
}
