package twoDimensionArrays;

public class TwoDimensionArray_1 {

	public static void main(String[] args) {
		int arr[][] = new int[3][5];
		arr[0][1] = 10;
		arr[0][2] = 20;
		arr[1][0] = 30;
		arr[1][1] = 60;
		arr[2][4] = 32;
		arr[1][2] = 10;
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				System.out.print(arr[i][j]+ " ");
			}
			System.out.println();
		}
	}
}
