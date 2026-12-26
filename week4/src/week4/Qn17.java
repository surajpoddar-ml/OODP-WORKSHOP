package week4;

public class Qn17 {
	static class CustomCheckedException extends Exception {
		public CustomCheckedException(String message) {
			super(message);
		}
	}

	static class CustomUncheckedException extends RuntimeException {
		public CustomUncheckedException(String message) {
			super(message);
		}
	}

	static void triggerChecked() throws CustomCheckedException {
		throw new CustomCheckedException("Must be caught or declared with throws.");
	}

	static void triggerUnchecked() {
		throw new CustomUncheckedException("No throws declaration required at compile time.");
	}

	public static void main(String[] args) {
		try {
			triggerChecked();
		} catch (CustomCheckedException ex) {
			System.out.println("Checked caught: " + ex.getMessage());
		}

		try {
			triggerUnchecked();
		} catch (CustomUncheckedException ex) {
			System.out.println("Unchecked caught: " + ex.getMessage());
		}
	}
}
