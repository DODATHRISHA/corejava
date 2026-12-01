package com.ExceptionHandling;

public class Unchecked5 {

	public static void main(String[] args) {

		int[] arr = new int[3];

		try {
			arr[0] = 10;
			arr[0] = 20;
			arr[0] = 30;
			arr[0] = 40;
			arr[0] = 50;
			arr[0] = 60;
		} catch (ArrayIndexOutOfBoundsException ar) {
			System.out.println(ar.getMessage());
		}

		for (int a : arr) {
			System.out.println(a);
		}
		System.out.println("main method ended");

	}

}
