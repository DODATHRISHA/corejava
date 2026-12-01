package com.ExceptionHandling;

import java.util.Scanner;

public class Unchecked4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("enter a number");
		int a = sc.nextInt();

		System.out.println("enter another numbers");
		int b = sc.nextInt();

		String name = "Java";

		try {
			System.out.println("in try");
			System.out.println(a / b);
			System.out.println(name.length());
		} catch (ArithmeticException e) {
			System.err.println("IN CATCH OF AE");

		} catch (NullPointerException ne) {
			System.err.println("in catch of NE");
		}

	}

}
