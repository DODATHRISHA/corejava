package exception;

import java.util.Scanner;

public class UncheckedAR {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("enter a number");
		int a = sc.nextInt();
		System.out.println("enter b number");
		int b = sc.nextInt();
		try {
			if (b == 0) {
				throw new ArithmeticException("divide by 0");
			}

			int total = a / b;
			System.out.println(total);

		} catch (ArithmeticException e) {
			System.out.println(e.getMessage());

		}
	}
}