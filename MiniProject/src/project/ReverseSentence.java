package project;

public class ReverseSentence {
	public static String reverseSentence(String str) {
		String[] arr = str.split(" ");
		String emptyString = "";
		for(String words : arr)
		{
			String reverseWord = "";
			for(int i = words.length()-1; i >=0; i--)
			{
				reverseWord += words.charAt(i);
			}
			emptyString += reverseWord + " ";
		}

		return emptyString;
	}
}
