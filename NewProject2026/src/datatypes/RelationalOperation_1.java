package datatypes;

public class RelationalOperation_1 {

	public static void main(String[] args) {
		// < less than operator
		System.out.println("< less than operator");
		System.out.println(12 < 8);
		System.out.println(1 < 8);
		System.out.println('a' < 'f');
		System.out.println(1 < 'j');

		System.out.println("------------------------------");
		System.out.println("> greater than operator");
		// > greater than operator
		System.out.println(12 > 8);
		System.out.println('d' > 81);
		System.out.println(9 > 'm');
		System.out.println(99 > 0);

		System.out.println("------------------------------");
		System.out.println("<= less than operator");
		// less than or equals to <=
		System.out.println(12 <= 8);
		System.out.println(12 <= 12);
		System.out.println(1 <= 8);
		System.out.println('k' <= 8);
		System.out.println('k' <= '<');

		System.out.println("------------------------------");
		System.out.println("greater than or equals to >=");
		// greater than or equals to >=
		System.out.println(12 >= 8);
		System.out.println('d' >= 81);
		System.out.println(9 >= 'm');
		System.out.println(99 >= 0);
		System.out.println(0 >= 0);

		System.out.println("------------------------------");
		System.out.println("equals to ==");
		System.out.println(12 == 8);
		System.out.println('d' == 81);
		System.out.println(19 == 19);
		System.out.println(99 == 0);
		System.out.println(0 == 0);

		System.out.println("------------------------------");
		System.out.println("not equals to !=");
		System.out.println(12 != 8);
		System.out.println('d' != 81);
		System.out.println(19 != 19);
		System.out.println(99 != 0);
		System.out.println(0 != 1);
		System.out.println(true != true);

	}

}
