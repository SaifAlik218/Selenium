package collectionPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EvenNumOfArrayList {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10, 25, 30, 45, 50, 65, 70);
		List<Integer>evenNumbers = new ArrayList<Integer>();
		for(int n : list)
		{
			if (n%2==0) {
				evenNumbers.add(n);
			}
		}
		System.out.println(evenNumbers);
//		evenNumbers.forEach(System.out::println);
	}

}
