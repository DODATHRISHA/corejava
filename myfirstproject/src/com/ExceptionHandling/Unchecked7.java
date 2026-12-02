package com.ExceptionHandling;

//java.lang.ClassCastException
class TestA {

}

class TestB extends TestA {

}

public class Unchecked7 {

	public static void main(String[] args) {
		TestB t = new TestB();

		TestA a = new TestA();

		TestA a1 = new TestB();

		TestB t1 = (TestB) new TestA();

	}

}
