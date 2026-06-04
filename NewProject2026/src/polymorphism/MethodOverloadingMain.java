package polymorphism;

public class MethodOverloadingMain {

	public static void main(String[] args) {
		MethodOverloading_1 m1 = new MethodOverloading_1();
		System.out.println(m1.add(10));
		System.out.println(m1.add(10, 20));
		System.out.println(m1.add(10, 20, 30));
	}

}
