package com.ExceptionHandling;

public class Unchecked2 {

	public static void main(String[] args) {
		System.out.println("main method started");

		try {
			System.out.println("in try");
			System.out.println(10/0);//AE
			
			System.out.println(10.5/0);//infinity
			System.out.println(1.5/0.0);//infinity
			System.out.println(10/0.0);//infinity
			
			System.out.println(0.0/0.0);//NaN(not a number)
			System.out.println(0/0.0);//NaN(not a number)
			System.out.println(0/0);//AE
			System.out.println(0.0/10);//AE
			
		} catch (ArithmeticException e) {
			System.err.println("in catch");
			System.err.println(e.getMessage());//description
			System.out.println(e.toString());//name+description
			e.printStackTrace();//name+description+location
			System.out.println(e);//to string a print 
		}
		System.out.println("main method ended");
	}
}
