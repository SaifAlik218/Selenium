package collections;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorMethod {

	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<String>();
		list.add("Apple");
		list.add("Mango");
		list.add("Chickoo");
		
		Iterator<String> itr = list.iterator();// alternate method for traversing an collection object
		while(itr.hasNext())//hasNext() checks whether the elements is present and returns true
		{
//			String fruits = itr.next();//it verifies the elements and moves the cursor to the next posiiton
			System.out.println(itr.next());
//			System.out.println(fruits);
		}

	}

}
