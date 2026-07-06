package hashSet;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FindReoccurrence {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Saif", "Kaif", "Saif", "Gundu", "Kaif", "Cindy", "Saif");
		// Expected output → Saif, Kaif
		Set<String> traverse = new HashSet<String>();
		Set<String> unique = new HashSet<String>();
//		if (!unique.contains(names)) {
//			unique.retainAll(names);
//		}
//		System.out.println(unique);
		for (String name : names) {
			if (traverse.contains(name)) 
			{
				unique.add(name);
			}
			else
			{
				traverse.add(name);
			}
//			if (!traverse.add(name)) {
//				unique.add(name);
//			}			
		}
		System.out.println(unique);	
		
	}

}
