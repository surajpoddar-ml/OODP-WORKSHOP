package week4;

public class Qn12 {
	static int testReturnInTry() {
		try {
			System.out.println("Inside try block.");
			return 10;
		} catch (Exception ex) {
			System.out.println("Inside catch block.");
			return 20;
		} finally {
			System.out.println("Finally executed after return in try.");
		}
	}

	static int testReturnInCatch() {
		try {
			int x = 10 / 0;
			return x;
		} catch (ArithmeticException ex) {
			System.out.println("Inside catch block after error.");
			return 30;
		} finally {
			System.out.println("Finally executed after return in catch.");
		}
	}

	public static void main(String[] args) {
		System.out.println("Returned from try: " + testReturnInTry());
		System.out.println("Returned from catch: " + testReturnInCatch());
	}
}
