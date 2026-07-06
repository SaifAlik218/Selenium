package hashSet;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Union {

	public static void union(Set<Integer> set1, Set<Integer> set2) {
		//merging both the teams
		Set<Integer>union = new HashSet<Integer>(set1);
		union.addAll(set2);
		System.out.println("===========Union=============");
		System.out.println("Set1: "+set1);
		System.out.println("Set2: "+set2);
		System.out.println("Union: "+union);
	}
	
	public static void intersaction(Set<Integer> set1, Set<Integer> set2)
	{
		// finding common
		Set<Integer>intersact = new HashSet<Integer>(set1);
		intersact.retainAll(set2);
		System.out.println("===========Intersact=============");
		System.out.println("Set1: "+set1);
		System.out.println("Set2: "+set2);
		System.out.println("intersact: "+intersact);
	}
	public static void difference(Set<Integer> set1, Set<Integer> set2)
	{
		// finding unique between both
		Set<Integer>diff = new HashSet<Integer>(set1);
		diff.removeAll(set2);
		System.out.println("===========Difference=============");
		System.out.println("Set1: "+set1);
		System.out.println("Set2: "+set2);
		System.out.println("intersact: "+diff);
	}
	
	public static void main(String[] args) {
		Set<Integer> set1 = new HashSet<Integer>(Arrays.asList(1, 2, 3, 4, 5,null));
		Set<Integer> set2 = new HashSet<Integer>(Arrays.asList(3, 4, 5, 6, 7,null, null));
		union(set1, set2);	
		Set<Integer> set3 = new HashSet<Integer>(Arrays.asList(1, 2, 3, 4, 5,null));
		Set<Integer> set4 = new HashSet<Integer>(Arrays.asList(3, 4, 5, 6, 7,null, null));
		intersaction(set3, set4);	
		Set<Integer> set5 = new HashSet<Integer>(Arrays.asList(1, 2, 3, 4, 5,null));
		Set<Integer> set6 = new HashSet<Integer>(Arrays.asList(3, 4, 5, 6, 7,null, null));
		difference(set5, set6);	
	}

}
