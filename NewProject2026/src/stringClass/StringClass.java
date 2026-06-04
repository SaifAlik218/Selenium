package stringClass;

public class StringClass {

	public static void main(String[] args) {
		String s1 = new String("Saif");
		String s2 = "Saif";
		String s3 = "Saif";
		System.out.println(s1.equals(s3));
		System.out.println(s1 == s3 );
		System.out.println(s2 == s3 );
	}

}
