package numbers;

public class SumOfEvenNumbers {

	public static void main(String[] args) {
		int n = 1234;
		int sum =0,rem=0;
		while(n!=0)
		{
			if(n%2==0)
			{
				rem=n%10;
				sum=rem+sum;
			}
			n=n/10;
		}
		System.out.println(sum);
	}
}
