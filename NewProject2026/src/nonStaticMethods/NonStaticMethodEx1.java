package nonStaticMethods;

public class NonStaticMethodEx1 {

	public static void main(String[] args) {
		//Static context area

		NonStaticMethodEx1 c1 = new NonStaticMethodEx1();
		System.out.println(c1);
		c1.m2();

	}

	public void m1() {
		//Non Static context area
		System.out.println("Hello World");
	}

	public void m2() {
		//Non Static context area
		System.out.println("Hello World with method 2");
	}

}
