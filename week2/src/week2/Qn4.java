package week2;

public class Qn4 {
	interface Flyable {
		void fly();
	}

	static class Bird implements Flyable {
		@Override
		public void fly() {
			System.out.println("Bird is flying.");
		}
	}

	static class Animal {
		void eat() {
			System.out.println("Animal is eating.");
		}
	}

	static class Eagle extends Animal implements Flyable {
		@Override
		public void fly() {
			System.out.println("Eagle is flying high.");
		}
	}

	public static void main(String[] args) {
		Eagle eagle = new Eagle();
		eagle.eat();
		eagle.fly();
	}
}
