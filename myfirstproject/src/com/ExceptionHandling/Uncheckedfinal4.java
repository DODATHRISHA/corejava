package com.ExceptionHandling;

public class Uncheckedfinal4 {

	public static void main(String[] args) {

	}

	int add() {
		int a = 100;
		try {
			return a * 2;
		} catch (Exception e) {
			return a* 3;
		} finally {
			return a * 4;
		}
	}

}
