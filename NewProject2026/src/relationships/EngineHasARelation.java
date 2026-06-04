package relationships;
//Composition relation
public class EngineHasARelation //Independent class
{
	//Composite Relation
	int engineNo;
	EngineHasARelation(int engineNo)
	{
		this.engineNo = engineNo;
	}
	public String engineStart(String engineStart)
	{
//		System.out.println("Start the engine");
		return engineStart;
	}
}
