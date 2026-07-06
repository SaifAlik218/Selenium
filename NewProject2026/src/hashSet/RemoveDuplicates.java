package hashSet;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicates {

	public static void main(String[] args) 
	{
		Set<Integer> list = new HashSet<Integer>(Arrays.asList(5,10,20,10,5,10,20,30));
		System.out.println("Size: "+list.size());
		list.forEach(System.out::println);

	}

}
