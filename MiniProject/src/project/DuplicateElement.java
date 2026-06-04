package project;

public class DuplicateElement {
	public static String findDuplicateElement(String[] arr) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i].equals(arr[j])) {
					return arr[i];
				}
			}
		}
		return " No duplicates found";
	}

	public static void main(String[] args) {
		String[] words = { "java", "c++", "python", "java" };
		System.out.println(findDuplicateElement(words));
	}
}
