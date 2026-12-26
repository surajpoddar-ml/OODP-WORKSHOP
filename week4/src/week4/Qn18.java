package week4;

import java.util.Scanner;

public class Qn18 {
	static class InvalidAgeException extends Exception {
		public InvalidAgeException(String message) {
			super(message);
		}
	}

	static void verifyAge(int age) throws InvalidAgeException {
		if (age < 18) {
			throw new InvalidAgeException("Age " + age + " is below 18. Not eligible.");
		}
		System.out.println("Age " + age + " is eligible.");
	}

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.print("Enter age: ");

		try {
			int personAge = input.nextInt();
			verifyAge(personAge);
		} catch (InvalidAgeException ex) {
			System.out.println("InvalidAgeException: " + ex.getMessage());
		} finally {
			input.close();
		}
	}
}
