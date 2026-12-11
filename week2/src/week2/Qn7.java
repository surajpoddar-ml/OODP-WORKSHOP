package week2;

public class Qn7 {
	static abstract class Shape {
		abstract double area();
	}

	static class Circle extends Shape {
		double radius;

		Circle(double radius) {
			this.radius = radius;
		}

		@Override
		double area() {
			return Math.PI * radius * radius;
		}
	}

	static class Rectangle extends Shape {
		double length;
		double width;

		Rectangle(double length, double width) {
			this.length = length;
			this.width = width;
		}

		@Override
		double area() {
			return length * width;
		}
	}

	public static void main(String[] args) {
		Circle circle = new Circle(5);
		Rectangle rectangle = new Rectangle(4, 6);

		System.out.println("Circle Area: " + circle.area());
		System.out.println("Rectangle Area: " + rectangle.area());
	}
}
