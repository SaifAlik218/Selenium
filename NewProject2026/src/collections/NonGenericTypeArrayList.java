package collections;
import java.util.*;

public class NonGenericTypeArrayList {

	public static void main(String[] args) {
		ArrayList list = new ArrayList();
		list.add("Saif");
		list.add(12);
		list.add(12.0);
		list.add(true);
		list.add(90.11f);
		System.out.println(list);

	}

}
