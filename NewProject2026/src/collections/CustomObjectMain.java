package collections;

import java.util.ArrayList;
import java.util.Iterator;

public class CustomObjectMain {
	// to add, access and remove 
	public static void main(String[] args) {
		ArrayList<CustomObject> studentList = new ArrayList<CustomObject>();
		studentList.add(new CustomObject(1, "Saif"));
		studentList.add(new CustomObject(2, "Sheela"));
		studentList.add(new CustomObject(3, "Kumar"));
		studentList.add(new CustomObject(4, "Anurag"));
		for (CustomObject customObject : studentList) {
			System.out.println(customObject);

		}
		studentList.remove(1);
		System.out.println("\nAfter removing object at index of 1");
		System.out.println(studentList);

		// Removing object using Iterator interface
		Iterator<CustomObject> itr = studentList.iterator();
		while (itr.hasNext()) {
			CustomObject student = itr.next();
			if (student.name.equals("Anurag")) {
				itr.remove();

			}
		}
		System.out.println("\nAfter removing object of Anurag");
		System.out.println(studentList);
		for(CustomObject sl : studentList)
		{
			if (sl.id == 1) 
			{
				studentList.remove(sl);
				System.out.println(sl + " Object has been removed");
			}
			else
			{
				System.out.println("Object not found");
			}
		}
	}

}
