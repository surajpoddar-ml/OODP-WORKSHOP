package week4;

public class Qn2 {
	public static void main(String[] args) {
		int numerator = 40;
		int denominator = 0;

		try {
			int quotient = numerator / denominator;
			System.out.println("Result: " + quotient);
		} catch (ArithmeticException ex) {
			System.out.println("Cannot divide by zero: " + ex.getMessage());
		}
	}
}
