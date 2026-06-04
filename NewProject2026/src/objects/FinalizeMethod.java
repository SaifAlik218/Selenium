package objects;

public class FinalizeMethod {
	String name;
	FinalizeMethod(String name)
	{
		this.name = name;
	}
	@Override
	public void finalize()
	{
		System.out.println("Finalize() is executed "+ name);
	}

	public static void main(String[] args) {
		FinalizeMethod f1 = new FinalizeMethod("Saif");
		FinalizeMethod f2 = new FinalizeMethod("Adam");
		// for making object as gc eligible we have make object null 
		f1 = null;
		f2 = null;
		
		//Calling System.gc(); for calling finalize()
		System.gc();
		
		System.out.println("Main method ends here");
		
	}

}
