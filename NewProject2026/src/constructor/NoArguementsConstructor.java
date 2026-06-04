package constructor;

public class NoArguementsConstructor {
	
	String name;
	int age;
	
	NoArguementsConstructor()//no arguements constructor
	{
		name = "unknown";
		age = 0;
	}
	
	public void display()
	{
		System.out.println("UserName:"+ name+" "+ "Age: "+age);
	}

	public static void main(String[] args) 
	{
		NoArguementsConstructor n1 = new NoArguementsConstructor();
		n1.display();
		NoArguementsConstructor n2 = new NoArguementsConstructor();
		n2.display();
	}

}
