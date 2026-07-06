package collectionPractice;

import java.util.HashMap;
import java.util.Map;

public class SalaryMoreThan {

	public static void main(String[] args) {
		Map<String, Integer> salaries = new HashMap<>();
		salaries.put("Saif",  12000);
		salaries.put("Kaif",  18000);
		salaries.put("Gundu", 34000);
		salaries.put("Cindy", 15000);
		salaries.put("Ravi",  9000);
	
		Map<String, Integer> empName = new HashMap<String, Integer>();
		for(Map.Entry<String, Integer> emp : salaries.entrySet())
		{
			if (emp.getValue() >= 15000) {
				empName.put(emp.getKey(), emp.getValue());
			}
		}
		System.out.println("List of employees earning salary more than 15000 : "+empName);
	}
}
