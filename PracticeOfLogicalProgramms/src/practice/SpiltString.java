package practice;

public class SpiltString {

	public static void main(String[] args) {
		String a = "\"abc-2019\"";
		a = a.replace("\"", "");
		String[] word = a.split("-");
		for (int i = 0; i < word.length; i++) {
			System.out.println("["+word[i]+"]");	
		}

	}

}
