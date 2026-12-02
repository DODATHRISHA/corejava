package com.ExceptionHandling;

public class Unchecked6 {

	public static void main(String[] args) {
		System.out.println("main method started");

		try {
			int a = 10;
			int b = 5;
			int c = a / b;
			
			String name = "java is simple";
			System.out.println(name.charAt(c));
			System.out.println("hello");
		} catch (StringIndexOutOfBoundsException es) {
			System.err.println(es.getMessage());
		}catch(ArithmeticException e) {
			System.err.println(e.getMessage());
		}

		System.out.println("main method ended");
	}

}
