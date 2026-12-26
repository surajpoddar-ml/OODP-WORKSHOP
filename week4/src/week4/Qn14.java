package week4;

public class Qn14 {
	public static void main(String[] args) {
		int[] values = { 12, 24 };

		for (int mode = 1; mode <= 2; mode++) {
			try {
				if (mode == 1) {
					int outcome = values[0] / 0;
					System.out.println(outcome);
				} else {
					System.out.println(values[4]);
				}
			} catch (ArithmeticException | ArrayIndexOutOfBoundsException ex) {
				System.out.println("Multi-catch handled: " + ex.getClass().getSimpleName() + " - " + ex.getMessage());
			}
		}
	}
}
