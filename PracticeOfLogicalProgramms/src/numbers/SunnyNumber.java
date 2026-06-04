package numbers;

public class SunnyNumber 
{
	public static void main(String[] args) {
		int n =3;
		boolean flag = false;
		for(int i = 1;i<=n+1;i++)
		{
			if(i*i==n+1)
			{
				flag = true;
				break;
			}
		}
		System.out.println(flag==true?"Sunny Number":"Not a Sunny Number");
	}
}
