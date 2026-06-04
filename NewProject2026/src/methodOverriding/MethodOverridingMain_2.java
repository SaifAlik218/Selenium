package methodOverriding;

public class MethodOverridingMain_2 {

	public static void main(String[] args) {
		MethodOverridingChild_2 m1 = new MethodOverridingChild_2("Saif","Ali");
		m1.Parent();
		MethodOverriding_2 m2 = new MethodOverridingChild_2("Kaif","Khan");
		m2.Parent("Khan1");
	}

}
