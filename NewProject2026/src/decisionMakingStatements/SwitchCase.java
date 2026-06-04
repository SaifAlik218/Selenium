package decisionMakingStatements;

public class SwitchCase {

	public static void main(String[] args) {
		int value = 1;
		switch (value) {
		case 1: {
			System.out.println("Hello bhai");
			break;
		}
		case 2: {
			System.out.println("Galat kholi me aya hai");
			break;
		}
		case 3:
			System.out.println("Dusre ki kholi me nhi aane ka");
			break;
		default:
			System.out.println("Isko apna ghar hi samajh");
		}
		System.out.println("Tu ghar ke bahar hai bhai");

	}

}
