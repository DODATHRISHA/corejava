package com.DSA;

public class SumOfEachColumn {

	public static void main(String[] args) {
		int[][] a = { { 5, 2, 8 }, { 9, 4, 1 }, { 6, 3, 7 } };

		for (int j = 0; j < a.length; j++) {
			int sum = 0;
			for (int i = 0; i < a.length; i++) {
				sum = sum + a[i][j];

			}
			System.out.println(sum);
		}
		
	}

}
