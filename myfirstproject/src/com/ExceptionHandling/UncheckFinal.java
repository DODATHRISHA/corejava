package com.ExceptionHandling;

import java.util.Scanner;

public class UncheckFinal {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a string");
		String str = sc.next();
		System.out.println(str);

		try {
			System.out.println("in try");
			System.out.println(10 / 0);
			
		} catch (Exception e) {
			System.err.println("in catch");
		} finally {
			System.out.println("in finally");
			sc.close();
		}
		System.out.println("main method started");
	}

}
