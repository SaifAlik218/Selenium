package loopingStatements;

public class WhileSumOfMultiplication {

	public static void main(String[] args) {
{
			int i = 1;
			int multi = 1;
			int num = 6;
			while (i <= num) {
				multi = i * multi;
				i++;
//				System.out.println("Sum : " + sum);
			}
			System.out.println("Multi : " + multi);
		}
	}

}
