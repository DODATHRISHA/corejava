package com.ExceptionHandling;

import java.io.FileWriter;
import java.io.IOException;

public class ChckedE {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");

		FileWriter fw = new FileWriter("C:\\test\\hello123.txt", true);
       
		fw.write("\nyamuna");
		

		fw.close();
		System.out.println("main method ended");

	}

}
