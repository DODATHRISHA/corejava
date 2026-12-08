package com.ExceptionHandling;

import java.util.Scanner;
//
public class ExceptionExample {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		try {
			System.out.println("enter a num");
			String a = sc.next();
			System.out.println("enter b num");
			String b = sc.next();
//
			int num1 = Integer.parseInt(a);
			int num2 = Integer.parseInt(b);

			int total = num1 / num2;
		} catch (ArithmeticException e) {
			System.err.println("invald-1");
			e.printStackTrace();
//
			try {
				int[] a = { 1, 2, 3, 4, 5 };
				System.out.println("enter array number");
				int index = sc.nextInt();
				a[index] = 5;
			} catch (ArrayIndexOutOfBoundsException ea) {
				System.err.println("invalid-2");
				e.printStackTrace();

			} catch (NumberFormatException en) {
				System.err.println("invalid-3");
				en.printStackTrace();
			}

		}

	}
}
