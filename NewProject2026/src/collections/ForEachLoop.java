package collections;

import java.util.ArrayList;

public class ForEachLoop {

	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<String>();
		list.add("Apple");
		list.add("Mango");
		list.add("Chickoo");
		
		for (String str : list) 
		{
			System.out.println(str);
			
		}

	}

}
