package com.arrays;

//WAP represent few names in Array..?
public class StudentNames {

	public static void main(String[] args) {

		///declaration
		String[] names;

		///creation
		names = new String[5];

		///initialization
		names[0] = "trisha";
		names[1] = "bunny";
		names[2] = "bhumika";
		names[3] = "nani";
		names[4] = "kavya";

		///Initialization

		for (int i = 0; i < names.length; i++) {
			System.out.println(names[i]);
		}
		
		System.out.println("***************");
		for(String n : names) {
			System.out.println(n);
		}

	}

}
