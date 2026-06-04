package test;

public class Student extends Object {
	String name;
	public Student(String name) 
	{
		this.name = name;
		
	}
	@Override
	public String toString()
	{
		return name;
		
	}

	public static void main(String[] args) 
	{
		Student s1 = new Student("Saif");
		System.out.println(s1);
	}

}
