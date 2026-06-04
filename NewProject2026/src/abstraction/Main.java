package abstraction;

public class Main {

	
	public static void main(String[] args) {
		Phone1 p = new Phone1();
		Demo1 d = new Phone1();//Upcasting
		d.display1();
		p.display1();
		p.child();
	}

}
