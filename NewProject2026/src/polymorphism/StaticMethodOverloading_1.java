package polymorphism;

public class StaticMethodOverloading_1 {
	public static void add() {
		System.out.println("Method with no arguement");
	}

	public static void add(int a) {
		System.out.println("Method with int arguement");
	}

	public static void add(int a, int b) {
		System.out.println("Method with int , int arguement");
	}

	public static void add(String b) {
		System.out.println("Method with String arguement");
	}

}
