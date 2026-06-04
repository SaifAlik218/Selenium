package objects;

public class TestNonStatic {

	public static void main(String[] args) {
		Employee e1 = new Employee();
		e1.name="Saif";
		e1.salary = 100000;
		e1.designation = "QA Engineer";
		
		System.out.println("Employee Details");
		System.out.println(e1.name+" "+ e1.salary+" "+e1.designation);

	}

}
