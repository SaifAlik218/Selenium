package collectionPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class FirstCharacterUsingHashMap {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Saif", "Kaif", "Sam", "Gundu", "Kevin", "Sana");
		// Expected output →
		// S → [Saif, Sam, Sana]
		// K → [Kaif, Kevin]
		// G → [Gundu]

		Map<Character, List<String>> list = new HashMap<>();
		for (String name : names) {
			char firstLetter = name.charAt(0);
			if (!list.containsKey(firstLetter)) {
				list.put(firstLetter, new ArrayList<>());
			}
			list.get(firstLetter).add(name);
		}
		for (Map.Entry<Character, List<String>> name : list.entrySet()) {
			System.out.println(name.getKey() + " -> " + name.getValue());
		}
	}
}
