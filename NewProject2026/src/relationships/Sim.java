package relationships;

// Aggregation Has-a relation
public class Sim // dependent class
{
	String type;
	int simNo;

	Sim(String type, int simNo) {
		this.type = type;
		this.simNo = simNo;
//		System.out.println(type);
//		System.out.println(simNo);
	}
}
