package numbers;

public class NeonNumber {

	public static void main(String[] args) {
		int n =9;
		int square=n*n;
		int temp=square;
		int sum =0;
		while(temp!=0)
		{
			int digit = temp%10;
			 sum = sum+ digit;
			 temp=temp/10;
		}
		System.out.println(sum==n?"Neon number":"Not a neon number");

	}

}
