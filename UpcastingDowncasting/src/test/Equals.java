package test;

public class Equals {

	public static void main(String[] args) {
		String s1 = "Saif";
		String s2 = new String("Saif");
		System.out.println(s1.equals(s2));
		System.out.println(s1 == s2);
	}
}
