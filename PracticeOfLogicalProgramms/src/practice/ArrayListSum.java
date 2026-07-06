package practice;

import java.util.ArrayList;

public class ArrayListSum {

	public static void main(String[] args) {
		ArrayList<Integer> num = new ArrayList<Integer>();
		num.add(3);
		num.add(2);
		num.add(9);

		int sum = 0;

		for (Integer list : num) {
			sum += list;
		}
		System.out.println(sum);

	}

}
