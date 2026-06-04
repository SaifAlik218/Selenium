package datatypes;

public class ConditionalOperator {

	public static void main(String[] args) {
		String s = (10==100?"Value is equal":"Value is not equal");
		System.out.println(s);
		
		int a = (10>20?10:20);
		System.out.println(a);

	}

}
