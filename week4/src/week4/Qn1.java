package week4;

public class Qn1 {
	static void causeStackOverflow(int count) {
		causeStackOverflow(count + 1);
	}

	public static void main(String[] args) {
		try {
			int value = 25 / 0;
			System.out.println(value);
		} catch (ArithmeticException ex) {
			System.out.println("Caught Exception (recoverable): " + ex.getMessage());
		}

		try {
			causeStackOverflow(1);
		} catch (StackOverflowError err) {
			System.out.println("Caught Error (serious JVM problem): " + err.getClass().getSimpleName());
		}

		System.out.println("Program finished.");
	}
}
