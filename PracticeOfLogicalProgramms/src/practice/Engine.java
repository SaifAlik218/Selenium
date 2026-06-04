package practice;

public class Engine {
	private int engineNo;
	private double cc;

	Engine(int engineNo, double cc) {
		this.engineNo = engineNo;
		this.cc = cc;
	}

	public int getEngineNo() {
		return engineNo;
	}

	public double getcc() {
		return cc;
	}

	public void displayEngineDetails() {
		System.out.println("EngineNo:" + engineNo + " cc:" + cc);
		System.out.println("------------------");
	}

}
