package object;

public class Demo2 {
	int diameter;
	Demo2(int diameter)
	{
		this.diameter = diameter;
	}
	@Override
	public String toString()
	{
		int radius = diameter / 5;
		return "Radius: "+ radius;
	}

	public static void main(String[] args) 
	{
		Demo2 d = new Demo2(5);
		System.out.println(d);

	}

}
