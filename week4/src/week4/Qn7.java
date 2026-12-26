package week4;

public class Qn7 {
	public static void main(String[] args) {
		String rawNumber = "abc";
		int[] marks = { 45, 78, 92 };

		try {
			int parsed = Integer.parseInt(rawNumber);
			System.out.println(marks[parsed]);
		} catch (NumberFormatException ex) {
			System.out.println("NumberFormatException caught: " + ex.getMessage());
		} catch (ArrayIndexOutOfBoundsException ex) {
			System.out.println("ArrayIndexOutOfBoundsException caught: " + ex.getMessage());
		} catch (Exception ex) {
			System.out.println("General Exception caught: " + ex.getMessage());
		}
	}
}
