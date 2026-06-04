package project;

public class CountOfOccurrence 
{
	public static int countOfOccurrence(String string,char character)
	{
		int count = 0;
		string = string.toLowerCase();
		character = Character.toLowerCase(character);
		for(int i = 0; i<string.length();i++)
		{
			if(string.charAt(i)==character)
			{
				count++;
			}
		}
		return count;
	}
	public static void main(String[] args) {
		System.out.println(countOfOccurrence("Saif", 's'));
	}
}
