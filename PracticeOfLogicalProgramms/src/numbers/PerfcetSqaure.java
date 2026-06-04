package numbers;

public class PerfcetSqaure 
{
	public static void main(String[] args) {
		int n =16;
		boolean flag =false;
		for(int i=1;i<=n;i++)
		{
			if(i*i==n)
			{
				flag = true;
			}
		}
		System.out.println(flag==true?"Perfect Sqaure number":"Not a perfect sqaure");
	}
}
