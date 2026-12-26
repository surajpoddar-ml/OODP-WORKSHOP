package week4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Qn22 {
	public static void main(String[] args) {
		Scanner userScanner = new Scanner(System.in);
		System.out.print("Enter filename to read: ");
		String fileName = userScanner.nextLine();

		try {
			File targetFile = new File(fileName);
			Scanner fileReader = new Scanner(targetFile);
			while (fileReader.hasNextLine()) {
				System.out.println(fileReader.nextLine());
			}
			fileReader.close();
		} catch (FileNotFoundException ex) {
			System.out.println("File not found: " + fileName);
		} finally {
			userScanner.close();
		}
	}
}
