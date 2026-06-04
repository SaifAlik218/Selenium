package practice;

public class PersonSLI 
{
	String name;
	int age;
	
	PersonSLI(String name,int age)
	{
		this.name = name;
		this.age = age;
	}
	public void displayPersonDetails()
	{
		System.out.println("Name:"+name+" Age:"+age);
	}
}
