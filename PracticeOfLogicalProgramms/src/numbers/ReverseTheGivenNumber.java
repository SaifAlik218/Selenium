package numbers;

public class ReverseTheGivenNumber 
{
	public static void main(String[] args) {
		int n = 7861;
		int rem =0;
		while(n!=0)
		{
			rem = n%10;
			System.out.print(rem);
			n=n/10;
		}
	}

}
