package loopingStatements;

public class NestedWhileLoop {

	public static void main(String[] args) {
//		int i = 1;
//		while (i <= 3) {
//			int j = 1;
//			while (j <= 3) {
//				System.out.print(j + ",");
//				j++;
//			}
//			System.out.println();
//			i++;
//		}
		int j = 1;
		while (j <= 3) {
//			for (char ch1 = 'i' ; ch1 <= 'k'; ch1++) 
//			{
//				
//				System.out.print(ch1+ " ");
//			}
//			System.out.println();
			char ch1 = 'i';
			while (ch1 <= 'k') {
				System.out.print(ch1 + " ");
				ch1++;
			}
			System.out.println();
			j++;
		}
	}
}
