package finalKeyword;

public class FinalVariable extends FinalMethod {
	static final int b = 10;

	public static void main(String[] args) {
		final int a = 10;
		System.out.println(a);
		System.out.println(b);
//		a = 20;
		FinalMethod f1 = new FinalMethod();
		f1.display();
	}

}
