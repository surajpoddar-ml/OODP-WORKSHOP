package week1;

class Rectangle {
	double width;
	double height;

	Rectangle(double width, double height) {
		this.width = width;
		this.height = height;
	}

	@Override
	public String toString() {
		return "Rectangle [Width: " + width + ", Height: " + height + "]";
	}
}

public class Question12 {
	public static void main(String[] args) {
		Rectangle rect = new Rectangle(5.0, 3.0);
		System.out.println(rect);
	}
}
