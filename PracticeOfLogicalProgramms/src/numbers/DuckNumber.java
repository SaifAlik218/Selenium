package numbers;

public class DuckNumber {

	public static void main(String[] args) {
		int n =7007;
		int rem =0,c=0;
		while(n!=0)
		{
			rem=n%10;
			if(rem==0)
			{
				c++;
				break;
			}
			n=n/10;
		}
		System.out.println(c>0?"Duck Number":"Not a Duck Number");

	}

}
