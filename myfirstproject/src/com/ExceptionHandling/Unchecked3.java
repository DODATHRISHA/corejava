package com.ExceptionHandling;

public class Unchecked3 {

	public static void main(String[] args) {
		System.out.println("main method started");

		String str = "trisha";
		System.out.println(str.length());// 8

		String str1 = "null";
		System.out.println(str1.length());// 4

		try {
			String str2 = null;
			System.out.println(str2.length());// null do any operation is NPE

		} catch (NullPointerException e) {
			System.err.println(e.getMessage());
			e.printStackTrace();

		}

		System.out.println("main method started");
		System.out.println("main method started");

	}

}
