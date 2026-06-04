package inBuiltClasses;

import java.util.Scanner;

public class ScannerClass {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the byte value");
		byte b = sc.nextByte();
		System.out.println("Enter the int value");
		int i = sc.nextInt();
		System.out.println("Enter the short value");
		short s = sc.nextShort();
		System.out.println("Enter the long value");
		long l = sc.nextLong();
		System.out.println("Enter the float value");
		float fl = sc.nextFloat();
		System.out.println("Enter the double value");
		double d = sc.nextDouble();
		System.out.println("Enter a character value");
		char ch = sc.next().charAt(0);
		System.out.println("Enter one word");
		String str = sc.next();
		System.out.println("Enter a line of characters");
		sc.nextLine();
		String str1 = sc.nextLine();
		System.out.println(b);
		System.out.println(i);
		System.out.println(s);
		System.out.println(l);
		System.out.println(fl);
		System.out.println(d);
		System.out.println(ch);
		System.out.println(str);
		System.out.println(str1);

	}

}
