package collectionPractice;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SortBySalary {

	public static void main(String[] args) {
		Map<String, Integer> salaries = new HashMap<>();
		salaries.put("Saif", 12000);
		salaries.put("Kaif", 18000);
		salaries.put("Gundu", 34000);
		salaries.put("Cindy", 15000);
		salaries.put("Ravi", 9000);

		List<Map.Entry<String, Integer>> list = new ArrayList<>(salaries.entrySet());
		list.sort(Comparator.comparingInt(Map.Entry::getValue));
//		list.forEach(System.out::println);
		for(Map.Entry<String, Integer>emp: list)
		{
			System.out.println(emp.getKey()+" = "+emp.getValue());
		}
	}

}
