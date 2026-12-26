package week4;

public class Qn20 {
	static void loadUserProfile() throws Exception {
		try {
			String data = null;
			System.out.println(data.length());
		} catch (NullPointerException rootCause) {
			throw new Exception("Failed to load user profile.", rootCause);
		}
	}

	public static void main(String[] args) {
		try {
			loadUserProfile();
		} catch (Exception ex) {
			System.out.println("Exception message: " + ex.getMessage());
			System.out.println("Original cause: " + ex.getCause());
		}
	}
}
