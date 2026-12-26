package week4;

import java.util.Scanner;

public class Qn6 {
	static class NegativeNumberException extends Exception {
		public NegativeNumberException(String message) {
			super(message);
		}
	}

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a positive integer: ");

		try {
			int num = input.nextInt();
			if (num < 0) {
				throw new NegativeNumberException("Negative number entered: " + num);
			}
			System.out.println("Valid number: " + num);
		} catch (NegativeNumberException ex) {
			System.out.println("Custom Exception: " + ex.getMessage());
		} finally {
			input.close();
		}
	}
}
