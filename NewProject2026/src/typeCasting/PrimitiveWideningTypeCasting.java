package typeCasting;

public class PrimitiveWideningTypeCasting {

	public static void main(String[] args) {
		int i = 23;
		double d = i;//implicit typecasting
		double d1 = (double)i;// explicit typecasting
		System.out.println(i);
		System.out.println(d);
		
		char ch = 'a';
		int c1 = (int)ch;// explicit typecasting
		System.out.println(c1);

	}

}
