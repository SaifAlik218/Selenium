package relationships;
//Composition relation
public class CarHasARelation // Dependent class
{
	
	String brand;
	int price;
	String color;
	
	EngineHasARelation engine;// established the connection i.e HasARelation
	
	CarHasARelation(String brand,int price,String color,EngineHasARelation engine)
	{
		this.brand = brand;
		this.price = price;
		this.color = color;
		this.engine = engine;
		
	}

	public static void main(String[] args) 
	{
		
		CarHasARelation c = new CarHasARelation("BMW",47774,"Grey",new EngineHasARelation(14344));	
		System.out.println("Brand "+c.brand+" Price"+ c.price+" Color"+c.color);
		System.out.println(c.engine);//address of engine object
		System.out.println("Engine no:"+c.engine.engineNo);
		System.out.println(c.engine.engineStart("Start the engine"));
		
	}

}
