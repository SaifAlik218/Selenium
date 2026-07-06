package hashSet;

import java.util.HashSet;
import java.util.Set;

public class FindDuplicateString {

	public static void main(String[] args) {
		String input = "automation";
		Set<Character> traverse = new HashSet<Character>();
		Set<Character> duplicate = new HashSet<Character>();
		for (int i = 0; i < input.length(); i++) 
		{
			char c=input.charAt(i);
			if (!traverse.add(c)) 
			{
				duplicate.add(c);
				
			}
		}
		System.out.println(duplicate);

	}

}
