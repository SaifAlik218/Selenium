package datatypes;

public class LogicalOROperator {

	public static void main(String[] args) {
		// user requirement
		String color1 = "yellow";
		String color2 = "red";
		String color3 = "pink";
		// Tshirt availablity
		String availableTshirtColor1 = "orange";
		String availableTshirtColor2 = "pink";

		System.out.println(color1 == availableTshirtColor1 || color2 == availableTshirtColor1
				|| color3 == availableTshirtColor1 || color1 == availableTshirtColor2 || color2 == availableTshirtColor2
				|| color3 == availableTshirtColor2);

	}

}
