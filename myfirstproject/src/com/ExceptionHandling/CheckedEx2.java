package com.ExceptionHandling;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

//FileNotFoundException
//read the content from the file to console
//Unhandled exception type FileNotFoundException
//Scenario 1: when we craete an object of fileReader
//Scenario 2: when file is not available

public class CheckedEx2 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");

//    Unhandled exception type FileNotFoundException
		FileReader fr = new FileReader("C:\\test\\hello123.txt");
		int i = fr.read();// Unhandled exception type IOException
		

		while (i != -1) {
			System.out.println((char) i);
			i = fr.read();
		}

		System.out.println("main method ended");

	}

}
