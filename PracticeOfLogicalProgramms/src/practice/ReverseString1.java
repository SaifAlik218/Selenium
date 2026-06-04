package practice;

public class ReverseString1 {

	public static void main(String[] args) {
		String str = "Selenium is an automation tool";
		String []arr = str.split(" ");
		String emptyString = "";
		for(String words:arr)
		{
			String reverseString = "";
			for(int i = words.length()-1; i>=0;i--)
			{
				reverseString += words.charAt(i);
			}
			emptyString += reverseString + " ";
		}
		System.out.println(emptyString);
	}
}
