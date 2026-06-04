package methodOverriding;

public class MethodOverridingMain_1 {

	public static void main(String[] args) {
		MethodOverriding_1 m1 = new MethodOverridingChild_1();//Upcasting object
		m1.parent();
		MethodOverridingChild_1 m2 = new MethodOverridingChild_1();//Normal object
		m2.parent();
	}

}
