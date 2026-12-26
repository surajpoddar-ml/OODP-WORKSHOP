package week4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Qn5 {
	static void readMissingFile() throws FileNotFoundException {
		File missing = new File("non_existent_notes.txt");
		Scanner fileScanner = new Scanner(missing);
		fileScanner.close();
	}

	public static void main(String[] args) {
		try {
			readMissingFile();
		} catch (FileNotFoundException ex) {
			System.out.println("Checked Exception handled: " + ex.getMessage());
		}

		try {
			String word = "hello";
			char letter = word.charAt(15);
			System.out.println(letter);
		} catch (StringIndexOutOfBoundsException ex) {
			System.out.println("Unchecked Exception handled: " + ex.getMessage());
		}
	}
}
