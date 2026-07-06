package hashSet;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class EmployeeWithSameData {

	String name;
	int salary;

	public EmployeeWithSameData(String name, int salary) {
		this.name = name;
		this.salary = salary;
	}

	@Override
	public int hashCode() {
		return Objects.hash(name, salary);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof EmployeeWithSameData)) {
			return false;
		}
		EmployeeWithSameData e = (EmployeeWithSameData) obj;
		return salary == e.salary && Objects.equals(name, e.name);
	}

	public static void main(String[] args) {
		Set<EmployeeWithSameData> list = new HashSet<EmployeeWithSameData>(
				Arrays.asList(new EmployeeWithSameData("Saif", 120000), new EmployeeWithSameData("Saif", 12000),
						new EmployeeWithSameData("Kaif", 10000))); 
		System.out.println(list.size());

	}

}
