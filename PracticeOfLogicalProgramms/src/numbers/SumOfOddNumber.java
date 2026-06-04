package numbers;

public class SumOfOddNumber {

	public static void main(String[] args) {
		int n = 12345;
		int rem =0,sum=0;
		while(n!=0)
		{
			if(n%1==0)
			{
				rem=n%10;
				sum=sum+rem;
			}
			n=n/10;
		}
		System.out.println(sum);
	}

}
