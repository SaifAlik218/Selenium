package methods;

public class AreaOfCircle {

	public static void main(String[] args) {
		
		AreaOfCircle a1 = new AreaOfCircle();
		System.out.println(a1.areaOfCircle(12));

	}

	public double areaOfCircle(int radius) {
		double value = 3.14 * radius * radius;
		return value;
	}

}
