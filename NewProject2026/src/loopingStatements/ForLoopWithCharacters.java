package loopingStatements;

public class ForLoopWithCharacters {

	public static void main(String[] args) {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print((char) ('a' + i + j) + " ");
			}
			System.out.println();
		}
		System.out.println("Characters");
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print((char) ('i' + i + j) + " ");
			}
			System.out.println();
		}
		
	}
}
