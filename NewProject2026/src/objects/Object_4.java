package objects;

public class Object_4 {
	
	String name;

	public void call() {
		System.out.println("Call method");
		name = "Saif";
		System.out.println(name);
	}

	public void display() {
		System.out.println("Display method");
		call();
	}

	public static void main(String[] args) {
		Object_4 obj = new Object_4();
		obj.display();
	}

}
