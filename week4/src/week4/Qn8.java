package week4;

public class Qn8 {
	public static void main(String[] args) {
		try {
			int[] arr = { 5, 10, 15 };

			try {
				int divided = arr[1] / 0;
				System.out.println(divided);
			} catch (ArithmeticException innerEx) {
				System.out.println("Inner catch: " + innerEx.getMessage());
			}

			System.out.println(arr[6]);
		} catch (ArrayIndexOutOfBoundsException outerEx) {
			System.out.println("Outer catch: " + outerEx.getMessage());
		}
	}
}
