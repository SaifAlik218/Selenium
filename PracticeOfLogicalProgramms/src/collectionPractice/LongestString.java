package collectionPractice;

import java.util.Arrays;
import java.util.List;

public class LongestString {

	public static void main(String[] args) {
		List<String> words = Arrays.asList("Selenium", "Java", "QA", "Automation", "Test");
		String largest = "";
		for (String word : words) {
			if (word.length() > largest.length()) {
				largest = word;
			}
		}
		System.out.println(largest);
	}
}
