package week4;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Qn19 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int validNumber = 0;
		boolean obtained = false;

		while (!obtained && scanner.hasNext()) {
			System.out.print("Enter a valid integer: ");
			try {
				validNumber = scanner.nextInt();
				obtained = true;
			} catch (InputMismatchException ex) {
				System.out.println("Invalid entry. Please enter digits only.");
				scanner.nextLine();
			}
		}

		if (obtained) {
			System.out.println("You entered: " + validNumber);
		}
		scanner.close();
	}
}
