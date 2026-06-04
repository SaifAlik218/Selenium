package project;

public class MissingNumber 
{
	public static int missingNumber(int []arr)
	{
		int sum1 = 0;
		int sum2 = 0;
		for(int i = 0; i <=arr.length-1;i++)
		{
			sum1 += arr[i];
		}
		for(int i = 0;i <=arr.length;i++)
		{
			sum2 += i;
		}
		int sum3 = sum1 - sum2;
		return sum3;
	}

}
