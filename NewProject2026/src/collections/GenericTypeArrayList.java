package collections;

import java.util.ArrayList;

public class GenericTypeArrayList {

	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<String>();
		list.add("Saif");
		list.add("1234");
		System.out.println(list);
		
		ArrayList<Integer> list1 = new ArrayList<Integer>();
		list1.add(123);
		list1.add(98);
		list1.add(311);
		list1.add(3, 1234);
		System.out.println(list1);
		

	}

}
