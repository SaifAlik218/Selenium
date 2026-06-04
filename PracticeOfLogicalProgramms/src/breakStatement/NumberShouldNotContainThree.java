package breakStatement;

public class NumberShouldNotContainThree {

	public static void main(String[] args) {
		for(int i=0;i<=10;i++)
		{
			if(i==3)
			{
				continue;
			}
			else
			{
				System.out.println(i);
			}
		}

	}

}
