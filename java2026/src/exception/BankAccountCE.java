package exception;

import java.util.Scanner;

class InvalidCustomerNameException extends Exception {
	InvalidCustomerNameException(String message) {
		super(message);
	}
}

class InvalidAccountNumberException extends Exception {
	InvalidAccountNumberException(String message) {
		super(message);
	}
}

class InvalidAgeException extends Exception {
	InvalidAgeException(String message) {
		super(message);
	}
}

class InsufficientDepositException extends Exception {
	InsufficientDepositException(String message){
		super(message);
	}
}

public class BankAccountCE {

	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);

		try {
			System.out.println("enter customer Name");
			String customerName = sc.nextLine();

			if (customerName.isEmpty()) {
				throw new InvalidCustomerNameException("invalid age");
			}

			System.out.println(" enter account Number");
			String accountNumber = sc.next();
			if (accountNumber.length() > 10) {
				throw new InvalidAccountNumberException("invaid Account Number ");

			}

			System.out.println(" enter customer Age");
			int customerAge = sc.nextInt();
			if (customerAge < 18) {
				throw new InvalidAgeException("inavlid customer Age");
			}

			System.out.println("enter initial Deposit");
			int initialDeposit = sc.nextInt();
			if (initialDeposit < 1000) {
				throw new InsufficientDepositException("inavalid initial Deposit");
		
			}
			System.out.println("Bank Account Registration Successful");

		} catch (InvalidCustomerNameException | InvalidAccountNumberException | InvalidAgeException
				| InsufficientDepositException e) {
			System.err.println(e.getMessage());
		} finally {
			System.out.println("finally block executed");
		}
	}
}
