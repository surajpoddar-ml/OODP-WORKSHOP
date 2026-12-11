package week2;

public class Qn11 {
	interface Readable {
		void read();
	}

	interface Writable {
		void write();
	}

	static class Book implements Readable, Writable {
		@Override
		public void read() {
			System.out.println("Reading a book.");
		}

		@Override
		public void write() {
			System.out.println("Writing in a book.");
		}
	}

	public static void main(String[] args) {
		Book book = new Book();
		book.read();
		book.write();
	}
}
