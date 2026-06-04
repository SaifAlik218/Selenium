package project;

public class Largest_SecondNumber {
	public static String largest_secondLargestNumber(int [] number)
	{
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;
		for(int i = 0 ; i<number.length;i++)
		{
			if(number[i] > largest)
			{
				secondLargest = largest;
				largest = number[i];
			}
			else if(number[i] > secondLargest && secondLargest!= largest)
			{
				secondLargest = number[i];
			}
		}
		
		return "Largest number: " + largest  + " Second Largest number: " + secondLargest;
	}
	public static void main(String[] args) {
		int [] numbers = {10,20,30,40};
 		System.out.println(largest_secondLargestNumber(numbers));
	}

}
