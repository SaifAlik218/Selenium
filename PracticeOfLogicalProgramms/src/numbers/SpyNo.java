package numbers;

public class SpyNo {

	public static void main(String[] args) {
		int n = 132;
		int sum =0;
		int multi = 1,rem =0;
		while(n!=0)
		{
			rem=n%10;
			sum=sum+rem;
			multi=multi*rem;
			n=n/10;
		}
		System.out.println(sum==multi?"Spy num":"Not a Spy num");
	}

}
