package collectionPractice;

import java.util.Arrays;
import java.util.List;

public class StringLengthGreaterThanFour {

	public static void main(String[] args) {
		List<String> words = Arrays.asList("Selenium", "Java", "QA", "Automation", "Test");
		for(String word : words)
		{
			if (word.length() <= 4) {
				System.out.println(word);
			}
		}

	}

}
