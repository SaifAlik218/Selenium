package practice;

import java.util.ArrayList;

public class ArrayListPractice2 {
	public static void main(String[] args) {
		ArrayList<Integer> num = new ArrayList<Integer>();
		num.add(1);
		num.add(3);
		num.add(6);

		for (Integer list : num) {
			System.out.println(list);
		}
	}

}
