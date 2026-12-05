package com.ExceptionHandling;

import java.io.File;
import java.io.IOException;
//for every checked exception there are 2 scenarios
//1.when compiler checks
//2.when you will get runtime exception

public class CheckedEx {

	public static void main(String[] args) {
		System.out.println("main method started");

		File f = new File("C:\\test\\hello21.txt");
		try {
			f.createNewFile();// Unhandled exception type IOException
		} catch (IOException e) {
           System.out.println(e.getMessage());
		}
		System.out.println("main method started");
	}

}
