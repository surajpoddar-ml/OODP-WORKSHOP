package week4;

public class Qn25 {
	static void checkPasswordUsingThrow(String password) {
		if (password.length() < 6) {
			throw new IllegalArgumentException("Password too short (thrown manually).");
		}
		System.out.println("Password accepted.");
	}

	static void validateDatabasePortUsingThrows(int port) throws Exception {
		if (port <= 0) {
			throw new Exception("Invalid port declared with throws: " + port);
		}
		System.out.println("Database port valid: " + port);
	}

	public static void main(String[] args) {
		try {
			checkPasswordUsingThrow("123");
		} catch (IllegalArgumentException ex) {
			System.out.println("Caught from throw method: " + ex.getMessage());
		}

		try {
			validateDatabasePortUsingThrows(-1);
		} catch (Exception ex) {
			System.out.println("Caught from throws method: " + ex.getMessage());
		}
	}
}
