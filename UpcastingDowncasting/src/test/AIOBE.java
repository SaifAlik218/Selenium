package test;

public class AIOBE {

	public static void main(String[] args) {
		int[] arr = new int[3];
		try
		{
			for(int i = 0;i< arr.length;i++)
			{
				System.out.println(arr[5]);
			}
		}
		catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e + " Exception Handled");
		}

	}

}
