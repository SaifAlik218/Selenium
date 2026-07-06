package collectionPractice;

import java.util.HashMap;
import java.util.Map;

public class EmployeeHighestSalary {

	public static void main(String[] args) {
		Map<String, Integer> salaries = new HashMap<>();
		salaries.put("Saif",  12000);
		salaries.put("Kaif",  18000);
		salaries.put("Gundu", 34000);
		salaries.put("Cindy", 15000);
		salaries.put("Ravi",  9000);
		
//		Set<Integer> sort = new LinkedHashSet<Integer>();
		String highestSalaryEmp = "";
		int highestSalary = 0;
		
		for(Map.Entry<String,Integer> entry : salaries.entrySet())
		{
			if (entry.getValue() > highestSalary) 
			{
				highestSalary = entry.getValue();
				highestSalaryEmp = entry.getKey();
			}
		}
		System.out.println("Highest Salary Emp: "+highestSalaryEmp);
		System.out.println("Highest Salary : "+highestSalary);
	}

}
