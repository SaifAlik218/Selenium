package datatypes;

public class Increment_PostIncrement {

	public static void main(String[] args) {
		int a = 12;
		int b = 13;
		int c = a++ + b++;
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println("a: " + a + " b: " + b + " c: " + c);

	}

}
