package com.ExceptionHandling;

public class Uncheckedfinal3 {

	public static void main(String[] args) {
		try {
			System.out.println("in try");
			System.out.println(10 / 2);
			System.exit(0);
		} catch (Exception e) {
			System.err.println("in catch");
			System.out.println(e.getMessage());
		} finally {
			System.out.println("in finally");

		}
	}

}
