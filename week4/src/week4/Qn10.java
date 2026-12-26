package week4;

import java.io.IOException;

public class Qn10 {
	static void openConnection(boolean available) throws IOException {
		if (!available) {
			throw new IOException("Server port is unreachable.");
		}
		System.out.println("Connection opened.");
	}

	public static void main(String[] args) {
		try {
			openConnection(false);
		} catch (IOException ex) {
			System.out.println("Handled in main: " + ex.getMessage());
		}
	}
}
