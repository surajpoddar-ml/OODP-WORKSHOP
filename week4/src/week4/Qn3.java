package week4;

import java.io.FileReader;
import java.io.IOException;

public class Qn3 {
	public static void main(String[] args) {
		System.out.println("Throwable");
		System.out.println(" |-- Error (OutOfMemoryError, StackOverflowError)");
		System.out.println(" |-- Exception");
		System.out.println("      |-- Checked Exceptions (IOException, SQLException, ClassNotFoundException)");
		System.out.println("      |-- RuntimeException / Unchecked (ArithmeticException, NullPointerException, ArrayIndexOutOfBoundsException)");
		System.out.println();

		try {
			int res = 10 / 0;
			System.out.println(res);
		} catch (RuntimeException uncheckedEx) {
			System.out.println("Unchecked example: " + uncheckedEx);
		}

		try {
			FileReader reader = new FileReader("missing_file_xyz.txt");
			reader.close();
		} catch (IOException checkedEx) {
			System.out.println("Checked example: " + checkedEx.getClass().getSimpleName());
		}
	}
}
