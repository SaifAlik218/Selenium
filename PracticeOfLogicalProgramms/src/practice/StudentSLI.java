package practice;

public class StudentSLI extends PersonSLI {
	double marks;

	StudentSLI(double marks, String name, int age) {
		super(name, age);
		this.marks = marks;
	}

	public void grade() {
		if (marks >= 75) {
			System.out.println("Distinction");
		} else if (marks >= 50) {
			System.out.println("Pass");
		} else
			System.out.println("Fail");
			System.out.println("--------------");
	}

	public static void main(String[] args) {
		StudentSLI s1 = new StudentSLI(86.9, "Saif", 21);
		s1.displayPersonDetails();
		s1.grade();
		StudentSLI s2 = new StudentSLI(50.9, "Asif", 22);
		s2.displayPersonDetails();
		s2.grade();
		StudentSLI s3 = new StudentSLI(44.9, "Jai", 21);
		s3.displayPersonDetails();
		s3.grade();
	}

}
