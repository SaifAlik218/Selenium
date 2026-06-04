package inheritance;

public class HierachalInheritanceHumanMain_1 {

	public static void main(String[] args) {
		HierachalInheritanceStudent_1 s1 = new HierachalInheritanceStudent_1();
		s1.walk();
		s1.talk();
		s1.study();
		System.out.println("------------");
		HierachalInheritanceTeacher_1 t1 = new HierachalInheritanceTeacher_1();
		t1.walk();
		t1.talk();
		t1.teach();
	}

}
