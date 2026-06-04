package object;

public class Student {
	String name;
	int age;
	Student(String name,int age)
	{
		this.name = name;
		this.age = age;
	}
	
	@Override
	public String toString()
	{
		return "Student name:" + name +", age:"+ age;
	}
	public static void main(String[] args) {
		Student s1 = new Student("Saif", 25);
		Student s2 = new Student("Phuja", 29);
		System.out.println(s1);
		System.out.println(s2);
	}
}
