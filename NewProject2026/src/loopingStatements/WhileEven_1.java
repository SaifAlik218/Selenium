package loopingStatements;

public class WhileEven_1 {

	public static void main(String[] args) {
		int i = 1;
		int num = 20;
		while(i<=num)
		{
			if(i%2==1)
			{
				System.out.println(i);
			}
			i++;
		}
	}

}
