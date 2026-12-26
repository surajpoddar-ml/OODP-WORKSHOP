package week4;

public class Qn16 {
	static void processOrder(int quantity) {
		try {
			if (quantity <= 0) {
				throw new IllegalArgumentException("Quantity must be greater than zero.");
			}
			System.out.println("Order processed for " + quantity + " items.");
		} catch (IllegalArgumentException ex) {
			System.out.println("Logged inside processOrder: " + ex.getMessage());
			throw ex;
		}
	}

	public static void main(String[] args) {
		try {
			processOrder(0);
		} catch (IllegalArgumentException ex) {
			System.out.println("Handled rethrown exception in main: " + ex.getMessage());
		}
	}
}
