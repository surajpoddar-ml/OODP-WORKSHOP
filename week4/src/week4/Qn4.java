package week4;

public class Qn4 {
	public static void main(String[] args) {
		int[] numbers = { 10, 20, 30 };
		String text = null;

		for (int step = 1; step <= 3; step++) {
			try {
				if (step == 1) {
					int ans = numbers[0] / 0;
					System.out.println(ans);
				} else if (step == 2) {
					System.out.println(numbers[5]);
				} else {
					System.out.println(text.length());
				}
			} catch (ArithmeticException ex) {
				System.out.println("Arithmetic error: " + ex.getMessage());
			} catch (ArrayIndexOutOfBoundsException ex) {
				System.out.println("Array index error: " + ex.getMessage());
			} catch (NullPointerException ex) {
				System.out.println("Null pointer error: object is null");
			}
		}
	}
}
