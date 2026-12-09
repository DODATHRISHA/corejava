package exception;

import java.util.Scanner;

class InvalidLicenseNumberException extends Exception {
	InvalidLicenseNumberException(String message) {
		super(message);
	}
}

class InvalidAgeForRegistratonException extends Exception {
	InvalidAgeForRegistratonException(String customerAge) {
		super(customerAge);
	}
}

class DrivingTestNotQualifiedException extends Exception {
	DrivingTestNotQualifiedException(String DriveTestQualified) {
		super(DriveTestQualified);
	}
}

class InsufficientAmountException extends Exception {
	InsufficientAmountException(String amount) {
		super(amount);
	}
}

public class Vechile {

	public static void main(String[] args) throws Exception {

		Scanner sc = new Scanner(System.in);

		try {
			System.out.println("enter a age");
			int customerAge = sc.nextInt();

			if (customerAge < 18) {
				throw new InvalidAgeForRegistratonException("invalid Age");
			}
			System.out.println("enter a licenseNumber");
			String licenseNumber = sc.next();

			if (licenseNumber.length() != 8) {
				throw new InvalidLicenseNumberException("invalid License Number");
			}
			System.out.println("enter a DriveTestQualified");
			boolean DriveTestQualified = sc.nextBoolean();

			if (!DriveTestQualified) {
				throw new DrivingTestNotQualifiedException("not Qualified");
			}
			System.out.println("enter a amount");
			int amount = sc.nextInt();

			if (amount < 1500) {
				throw new InsufficientAmountException("invalid");

			}

		}

		catch (InvalidAgeForRegistratonException ea) {
			System.out.println(ea.getMessage());
			System.exit(0);
		} catch (InvalidLicenseNumberException e) {
			System.out.println(e.getMessage());
			System.exit(0);
		} catch (DrivingTestNotQualifiedException et) {
			System.out.println(et.getMessage());
			System.exit(0);
		} catch (InsufficientAmountException ei) {
			System.out.println(ei.getMessage());
			System.exit(0);
		}
	}
}