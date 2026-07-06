package hashSet;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class CheckWhetherElementsPresent {

	public static void main(String[] args) {
		boolean flag = false;
		Set<String> cities = new HashSet<>(Arrays.asList("Hyderabad", "Mumbai", "Delhi", "Chennai"));
		if (cities.contains("Mumbai")) {
			System.out.println(cities);
		}
	}

}
