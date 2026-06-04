package upcasting;

public class AnimalMainUpcasting {

	public static void main(String[] args) {
		AnimalUpcasting a1 = new DogUpcasting();
		a1.walk();
		System.out.println(a1);

	}

}
