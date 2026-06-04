package abstraction;

public class Circle_2 extends Shape_2 
{ 
	int radius;
	Circle_2(int radius)
	{
		this.radius = radius;
	}
	
	@Override
	public void draw()
	{
		System.out.println("Draw a circle");
		
	}
	@Override
	public double area()
	{
		return Math.PI * radius * radius;
	}

}
