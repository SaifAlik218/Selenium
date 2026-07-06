package practice;

public class RevereStringWord {

	public static void main(String[] args) {
		String str = "\"My name is Saif\"";
		str=str.replace("\"", "");
		String [] word = str.split(" ");
		for (int i = word.length-1;i>=0;i--) 
		{
			System.out.print(word[i]+" ");	
		}

	}

}
