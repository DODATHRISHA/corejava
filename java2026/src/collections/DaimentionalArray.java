package collections;

public class DaimentionalArray {

	public static void main(String[] args) {

		int arr[][] = { { 1, 3 }, { 2, 3 }, { 1, 9 }, { 5, 6 } };

		for (int i = 0; i < arr.length; i++) {
			int start = arr[i][0];
			int end = arr[i][1];
			int count = 0;
			for (int j = 0; j < arr.length; j++) {

				if (start >=arr[j][0] && end <=arr[j][1] && i!=j) {
					count = 1;
					break;
				}

			}
			System.out.println(count);
		}
	}

}
