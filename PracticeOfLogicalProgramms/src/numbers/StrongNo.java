package numbers;

public class StrongNo {
	static int factorial(int n)
	{
		int fact =1;
		for(int i=1;i<=n;i++)
		{
			fact = fact*i;
		}
		return fact;	
	}

	public static void main(String[] args) {
		int n = 145,n1=n,sum=0,rem=0;
		while(n!=0)
		{
			rem=n%10;
			sum=sum+factorial(rem);
			n=n/10;
		}
		System.out.println(n1==sum?"Strong Num":"Not a Strong Num");

	}

}
