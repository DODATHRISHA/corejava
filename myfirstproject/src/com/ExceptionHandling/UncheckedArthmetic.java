package com.ExceptionHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

// whennever we use only try then will get CE like below
//Syntax error, insert "Finally" to complete TryStatement
public class UncheckedArthmetic {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);

		try {
			System.out.println("enter a number");
			int a = sc.nextInt();

			System.out.println("enter b number");
			int b = sc.nextInt();

			System.out.println(a / b);

		} catch (ArithmeticException e) {
			System.err.println("in catch of AE");
			e.printStackTrace();
		} catch (InputMismatchException e) {
			System.out.println(" in catch of IME");
			e.printStackTrace();
		}

		System.out.println("good morning");
		System.out.println("have a good day");
		System.out.println("all the best");

	}

}
