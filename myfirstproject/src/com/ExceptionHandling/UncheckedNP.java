package com.ExceptionHandling;

public class UncheckedNP {

	public static void main(String[] args) {
		String a = null;

		try {
			System.out.println(a.length());
		} catch (NullPointerException e) {
			System.err.println("invalid");
		} finally {
			System.out.println("finally");

		}
	}

}