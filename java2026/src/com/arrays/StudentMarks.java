package com.arrays;

public class StudentMarks {

	public static void main(String[] args) {

		int[] marks = { 99, 98, 97, 96, 95, 94 };
		int sum = 0;
		int avg = 0;
		//using for loop
		for (int i = 0; i < marks.length; i++) {
			sum = sum+marks[i];
			avg = sum / marks.length;
		}
		System.out.println("avg:" + avg);
		System.out.println("sum:" + sum);

		//using for each
		for (int a : marks) {
			sum += a;
			avg = sum / marks.length;
		}
		System.out.println("avg:" + avg);
		System.out.println("sum:" + sum);
	}

}