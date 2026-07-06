package collectionPractice;

import java.util.Arrays;
import java.util.List;

public class SmallestString {

	public static void main(String[] args) {
		List<String> words = Arrays.asList("Selenium", "Java", "QA", "Automation", "Test");
		String smallest = words.get(0);
		for (String small : words) {
			if (small.length() < smallest.length()) {
				smallest = small;
			}
		}
		System.out.println(smallest);
	}
}
