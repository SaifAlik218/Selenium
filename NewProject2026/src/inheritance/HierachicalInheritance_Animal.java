package inheritance;

public class HierachicalInheritance_Animal 
{
	public void eat()
	{
		System.out.println("An animal can eat");
	}

}
class Mammal extends HierachicalInheritance_Animal
{
	public void walk()
	{
		System.out.println("Mammals can walk");
	}
}
class Dog extends HierachicalInheritance_Animal
{
	public void bark()
	{
		System.out.println("Dog can bark");
	}
}
