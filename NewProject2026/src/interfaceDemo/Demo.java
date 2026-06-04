package interfaceDemo;

public interface Demo 
{
	public static void display()
	{
		System.out.println("Static method of Interface");
	}
	public static void main(String[] args) {
		Demo.display();
	}
}
// In interface, static methods are not inherited in child class
// hence, it can be called using interfaceName.methodName