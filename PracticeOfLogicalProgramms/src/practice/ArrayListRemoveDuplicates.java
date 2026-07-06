package practice;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListRemoveDuplicates {

	public static void main(String[] args) {
		ArrayList<Integer>list = new ArrayList<Integer>();
		list.add(3);
		list.add(3);
		list.add(1);
		list.add(5);
		list.add(2);
		
		ArrayList<Integer>unique = new ArrayList<Integer>();
		for(Integer num : list)
		{
			if (!unique.contains(num)) {
				unique.add(num);
			}
		}	
		System.out.println(unique);
	}
}
