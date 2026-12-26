package week4;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Qn13 {
	public static void main(String[] args) {
		try {
			File sampleFile = File.createTempFile("week4_sample_", ".txt");
			sampleFile.deleteOnExit();

			try (FileWriter writer = new FileWriter(sampleFile)) {
				writer.write("Java try-with-resources test line.");
			}

			try (BufferedReader reader = new BufferedReader(new FileReader(sampleFile))) {
				String line;
				while ((line = reader.readLine()) != null) {
					System.out.println("Read line: " + line);
				}
			}
		} catch (IOException ex) {
			System.out.println("File error: " + ex.getMessage());
		}
	}
}
