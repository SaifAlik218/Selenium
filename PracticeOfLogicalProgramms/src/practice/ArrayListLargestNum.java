package practice;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListLargestNum {

	public static void main(String[] args) {
		ArrayList<Integer>num = new ArrayList<Integer>();
		num.add(4);
		num.add(1);
		num.add(9);
		num.add(5);
		
//		int max = num.get(0);
		Collections.sort(num);
		int last = num.get(3);
//		for (Integer list : num) {
//			if (list > max) 
//			{
//				max = list;
//				
//			}
//		}
		System.out.println(last);
	}

}
