package collectionPractice;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class AddElementsInLinkedList {

	public static void main(String[] args) {
		LinkedList<String> list = new LinkedList<>(Arrays.asList("Saif", "Kaif", "Gundu"));
		list.addFirst("Babu");
		list.addLast("Cindy");
		list.add(2, "Ravi");
		System.out.println(list);
	}

}
