package collectionPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReverseArrayList {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
		// Expected output → [5, 4, 3, 2, 1]
		List<Integer>sort = new ArrayList<Integer>();
		for (int i = list.size()-1; i >= 0; i--) {
			sort.add(list.get(i));
		}
		System.out.println(sort);
	}
}
