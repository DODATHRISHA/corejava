package com.ExceptionHandling;

import java.io.FileWriter;
import java.io.IOException;

public class CheckedEx3 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");

		FileWriter fw = new FileWriter("C:\\test\\hello123.txt");
       
		fw.write("Divya");
		

		fw.close();
		System.out.println("main method ended");

	}

}
