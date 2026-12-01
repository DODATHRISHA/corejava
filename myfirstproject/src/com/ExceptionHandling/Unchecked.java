package com.ExceptionHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Unchecked {

	public static void main(String[] args) {

		try {
			Scanner sc = new Scanner(System.in);
			System.out.println("enter a");
			int a = sc.nextInt();
			System.out.println("enter b");
			int b = sc.nextInt();
			int c = a / b;
			System.out.println("enter name");
			String s = null;
			System.out.println("enter p");
			int[] p = new int[7];
			System.out.println(c);
		} catch (ArithmeticException e) {
			System.err.println("Cannot divide by zero");
		} catch (ArrayIndexOutOfBoundsException e) {
			System.err.println("Array Index Out Of Bounds");
		} catch (NullPointerException e) {
			System.err.println("Null value cannot be accessed");
		} catch (InputMismatchException e) {
			System.err.println("Input MisMatch Exception");
		} finally {
			System.out.println("Program continues...");
		}

	}
}
