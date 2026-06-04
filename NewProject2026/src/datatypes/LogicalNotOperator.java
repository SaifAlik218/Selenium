package datatypes;

public class LogicalNotOperator {
	public static void main(String[] args) {
		// user requirement
		String color1 = "yellow";
		String color2 = "maroon";

		// Store availability
		String availableTshirtColor1 = "blue";
		boolean choice = (!(color1 == availableTshirtColor1 || color2 == availableTshirtColor1));
		System.out.println(choice);
		
		int a = 12;
		System.out.println(a);
		int b = 13;
		System.out.println(b);
		int c = ++a + ++b;
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);

	}
}
