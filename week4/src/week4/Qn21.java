package week4;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Qn21 {
	public static void main(String[] args) {
		BufferedReader bufferedReader = null;

		try {
			File resourceFile = File.createTempFile("week4_resource_", ".txt");
			resourceFile.deleteOnExit();

			FileWriter writer = new FileWriter(resourceFile);
			writer.write("Resource management with finally.");
			writer.close();

			bufferedReader = new BufferedReader(new FileReader(resourceFile));
			System.out.println("File content: " + bufferedReader.readLine());
		} catch (IOException ex) {
			System.out.println("IO Error: " + ex.getMessage());
		} finally {
			if (bufferedReader != null) {
				try {
					bufferedReader.close();
					System.out.println("Resource closed in finally block.");
				} catch (IOException closeEx) {
					System.out.println("Failed to close resource: " + closeEx.getMessage());
				}
			}
		}
	}
}
