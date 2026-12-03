package week1;

class Book {
	String title;
	String author;
	int year;

	Book(String title, String author, int year) {
		this.title = title;
		this.author = author;
		this.year = year;
	}

	@Override
	public String toString() {
		return "Book [Title: " + title + ", Author: " + author + ", Year: " + year + "]";
	}
}

public class Question11 {
	public static void main(String[] args) {
		Book book = new Book("Java Basics", "Suraj", 2026);
		System.out.println(book);
	}
}
