package week4;

public class Qn24 {
	public static void main(String[] args) {
		String[] rawEntries = { "50", "invalid", "25", "0", "10" };
		int baseDividend = 100;

		for (String entry : rawEntries) {
			try {
				int divisor = Integer.parseInt(entry);
				int result = baseDividend / divisor;
				System.out.println("100 / " + divisor + " = " + result);
			} catch (NumberFormatException ex) {
				System.out.println("Skipping non-numeric entry: " + entry);
			} catch (ArithmeticException ex) {
				System.out.println("Skipping zero divisor: " + entry);
			}
		}

		System.out.println("All entries processed safely without program crash.");
	}
}
