package decisionMakingStatements;

public class SwitchCaseEvenOrOdd {

	public static void main(String[] args) {
		int val = 12;
		switch (val % 2) {
		case 0: {
			System.out.println("Entered number is even");
			break;
		}
		default:
			System.out.println("Entered number is odd");
		}
	}

}
