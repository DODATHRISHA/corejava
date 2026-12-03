package com.ExceptionHandling;

import java.util.Scanner;

public class UncheckedNFE {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {
			System.out.println("enter a num");
			String a = sc.next();
			System.out.println("enter b num");
			String b = sc.next();
			

			int num1 = Integer.parseInt(a);
			int num2 = Integer.parseInt(b);
			int total = num1 / num2;
			System.out.println(total);
		} catch (NumberFormatException e) {
			System.err.println("Cannot divide by zero");
		} finally {
			System.err.println("finally");
		}
	}

}
