package loopingStatements;

import java.util.Scanner;

public class DoWhileLoop_1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str;
		do {
			System.out.println("Hello world");
			System.out.println("Hi");
			str = sc.next();
			
		} while (str.equals("yes"));
		System.out.println(str);

	}

}
