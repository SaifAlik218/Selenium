package collectionPractice;

import java.util.Arrays;
import java.util.List;

public class FIrstNonRepeatingNumber {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 3, 5, 1, 1);
//		Collections.sort(numbers);
		
		for(int i = 0 ; i < numbers.size();i++)
		{
			int count = 0;
			for (int j = 0; j < numbers.size();j++) 
			{
				if (numbers.get(i).equals(numbers.get(j))) {
					count++;
				}
			}
			if (count == 1) 
			{
				System.out.println("First non repeating num:"+ numbers.get(i));
				break;
			}
		}
	}
}
