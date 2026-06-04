package nonStaticMethods;

import methods.RupeeIntoDollar;
import methods.AreaCircumference;

public class NonStaticMethodEx3 {

	public static void main(String[] args) {
		RupeeIntoDollar.rupeeIntoDollar(1);
		AreaCircumference a1 = new AreaCircumference();
		System.out.println(a1.areaCircumference(12));

	}

}
