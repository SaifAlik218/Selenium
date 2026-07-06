package practice;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListReverseOrder {

	public static void main(String[] args) {
		ArrayList<Integer>list = new ArrayList<Integer>();
		list.add(3);
		list.add(3);
		list.add(1);
		list.add(5);
		list.add(2);
		Collections.reverse(list);
		System.out.println(list);
	}

}
