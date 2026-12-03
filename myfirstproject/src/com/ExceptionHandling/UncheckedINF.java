package com.ExceptionHandling;

import java.util.Scanner;

public class UncheckedINF {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {
			int[] a = { 1, 2, 3, 4, 5 };
			System.out.println("enter a array number");
			int index = sc.nextInt();
			a[index] = 4;
		} catch (ArrayIndexOutOfBoundsException e) {
			System.err.println("invalid");
		} finally {
			System.err.println("finally");
		}
	}

}
