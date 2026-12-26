package week4;

import java.util.Scanner;

public class Qn9 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter percentage (0 to 100): ");

		try {
			double percentage = scanner.nextDouble();
			if (percentage < 0 || percentage > 100) {
				throw new IllegalArgumentException("Percentage must be between 0 and 100.");
			}
			System.out.println("Recorded percentage: " + percentage);
		} catch (IllegalArgumentException ex) {
			System.out.println("Invalid input: " + ex.getMessage());
		} finally {
			scanner.close();
		}
	}
}
