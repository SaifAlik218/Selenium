package ListProject;

import java.util.ArrayList;

public class MainClass {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Student st1 = new Student(123, "Bheem", 68.97);
		Student st2 = new Student(342, "Chutki", 98.67);
		Student st3 = new Student(232, "Kalia", 56.87);
		Student st4 = new Student(111, "Dholu", 60.97);
		Student st5 = new Student(343, "Bholu", 61.97);

		ArrayList<Student> stList = new ArrayList<Student>();
		stList.add(st1);
		stList.add(st2);
		stList.add(st3);
		stList.add(st4);
		stList.add(6,st5);
		System.out.println("Total student:" + stList.size());//Printing the no.of student
		System.out.println(stList);//internally it calls the toString() so it is printing the address of all the elements

		System.out.println("Student list");
		System.out.println("-------------------------");
		System.out.println("RollNo\tName\tMarks");
		System.out.println("-------------------------");
//		for (Student st : stList) {
//			System.out.println(st.getRollno() + "\t" + st.getName() + "\t" + st.getMarks());
//		}
		//normal for loop will work only on index based structure 
		//as ArrayList also follows the index based so we can use for loop
		for(int i=0;i<stList.size();i++)
		{
			Student st = stList.get(i);
			System.out.println(st.getRollno() + "\t" + st.getName() + "\t" + st.getMarks());
		}
		System.out.println("Update marks of kalia");
		for (Student st : stList) {
			if (st.getName().equalsIgnoreCase("Kalia"))//it is searching for the name in the list and updating the names
			{
				st.setMarks(79.01);
			}
		}
		System.out.println();
		System.out.println("Student list");
		System.out.println("-------------------------");
		System.out.println("RollNo\tName\tMarks");
		System.out.println("-------------------------");
		for (Student st : stList) {
			System.out.println(st.getRollno() + "\t" + st.getName() + "\t" + st.getMarks());
		}
		System.out.println("Main method ended");
	}

}
