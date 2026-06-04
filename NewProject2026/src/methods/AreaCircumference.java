package methods;

public class AreaCircumference {

	public static void main(String[] args) {
		
		System.out.println(areaCircumference(12));
		

	}
	public static double areaCircumference(int radius )
	{
		double circum =  radius * radius * 3.14;
		return circum;
	}
}
