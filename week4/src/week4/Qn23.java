package week4;

public class Qn23 {
	static class InsufficientBalanceException extends Exception {
		public InsufficientBalanceException(String message) {
			super(message);
		}
	}

	static class DailyLimitExceededException extends Exception {
		public DailyLimitExceededException(String message) {
			super(message);
		}
	}

	static void withdraw(double balance, double amount) throws InsufficientBalanceException, DailyLimitExceededException {
		if (amount > 25000) {
			throw new DailyLimitExceededException("Withdrawal exceeds daily limit of 25000.");
		}
		if (amount > balance) {
			throw new InsufficientBalanceException("Insufficient balance for withdrawal of " + amount);
		}
		System.out.println("Withdrawn: " + amount + ", Remaining: " + (balance - amount));
	}

	public static void main(String[] args) {
		double currentBalance = 15000;
		double[] requests = { 5000, 20000, 30000 };

		for (double req : requests) {
			try {
				withdraw(currentBalance, req);
			} catch (InsufficientBalanceException | DailyLimitExceededException ex) {
				System.out.println("Transaction failed: " + ex.getMessage());
			}
		}
	}
}
