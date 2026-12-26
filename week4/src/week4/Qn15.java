package week4;

import java.io.IOException;

public class Qn15 {
	static void stepThree() throws IOException {
		throw new IOException("Disk read failure in stepThree.");
	}

	static void stepTwo() throws IOException {
		stepThree();
	}

	static void stepOne() throws IOException {
		stepTwo();
	}

	public static void main(String[] args) {
		try {
			stepOne();
		} catch (IOException ex) {
			System.out.println("Propagated exception caught in main: " + ex.getMessage());
		}
	}
}
