package exception;

import java.util.Scanner;

class InvalidStudentNameException extends Exception {
	InvalidStudentNameException(String message) {
		super(message);
	}
}

class InvalidStudentAgeException extends Exception {
	InvalidStudentAgeException(String message) {
		super(message);
	}
}

class InvalidLicenseNumberException extends Exception {
	InvalidLicenseNumberException(String message) {
		super(message);
	}
}

class MedicalTestFailedException extends Exception {
	MedicalTestFailedException(String message) {
		super(message);
	}
}

class InsufficientAdmissionFeeException extends Exception {
	InsufficientAdmissionFeeException(String message) {
		super(message);
	}
}

public class OnlineDriving {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		try {

			System.out.println("enter a student");
			String student = sc.nextLine();
			if (student.isEmpty()) {
				throw new InvalidStudentNameException("Invalid Student Name");
			}

			System.out.println("enter a age");
			int age = sc.nextInt();
			if (age < 18) {
				throw new InvalidStudentAgeException("invalid age");
			}

			System.out.println("enter medical test");
			boolean medicaltest = sc.nextBoolean();
			if (!medicaltest) {
				throw new MedicalTestFailedException("invalid Medical");
			}

			System.out.println("enter License");
			String InvalidLicense = sc.next();
			if (InvalidLicense.length() < 8) {
				throw new InvalidLicenseNumberException("invaid Invalid License");
			}

			System.out.println("enter admission fee");
			int admissionfee = sc.nextInt();
			if (admissionfee < 2000) {
				throw new InsufficientAdmissionFeeException("invalid admission fee");
			}
			System.out.println("Driving School Admission Successful");
		}

		catch (InvalidStudentNameException | InvalidStudentAgeException | MedicalTestFailedException
				| InsufficientAdmissionFeeException | InvalidLicenseNumberException e) {
			System.err.println(e.getMessage());
		}

	}

}

