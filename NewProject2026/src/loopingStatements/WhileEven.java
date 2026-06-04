package loopingStatements;

public class WhileEven {

	public static void main(String[] args) {
		int i = 1;
		int num = 100;
		while(i<=num)
		{
			if(i%2==0)
			{
				System.out.println(i);
			}
			i++;
		}

	}

}
