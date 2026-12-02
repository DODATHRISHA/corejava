package com.ExceptionHandling;

import java.util.Scanner;

public class UncheckedAR {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		try {
			System.out.println("enter a num");
			int a = sc.nextInt();
			System.out.println("enter b num");
			int b = sc.nextInt();
			int c = a / b;
			System.out.println("result:"+c);
		} catch (ArithmeticException e) {
			System.err.println("invalid");
		} finally {
			System.out.println("finally");
		}
	}

}
