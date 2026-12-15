package com.arrays;

public class Student {

	public static void main(String[] args) {

		///declaration
		int[] ages;

		///craetion
		ages = new int[10];

		// initialization
		ages[0] = 20;
		ages[1] = 21;
		ages[2] = 22;
		ages[3] = 23;
		ages[4] = 24;
		ages[5] = 25;
		ages[6] = 26;
		ages[7] = 27;
		ages[8] = 28;
		ages[9] = 29;

		///reprasation
		for (int i = 0; i < ages.length; i++) {
			System.out.println(ages[i]);
		}
		
		
		///reprasention using for each
		System.out.println("*************");
		for(int age:ages) {
			System.out.println(age);
		}

	}

}
