package collectionPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class ConvertArrayListToHashSetToTreeSet {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<Integer>(Arrays.asList(5, 3, 1, 4, 2, 3, 5, 1));
		System.out.println("Arraylist : " + list);
		Set<Integer> set = new HashSet<Integer>(list);
		System.out.println("HashSet : " + set);
		Set<Integer> tree = new TreeSet<Integer>(list);
		System.out.println("TreeSet : " + tree);

	}

}
