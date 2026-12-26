package week4;

public class Qn11 {
	public static void main(String[] args) {
		try {
			int total = 100 / 5;
			System.out.println("Division output: " + total);
		} catch (ArithmeticException ex) {
			System.out.println("Error: " + ex.getMessage());
		} finally {
			System.out.println("Finally block always executes.");
		}
	}
}
