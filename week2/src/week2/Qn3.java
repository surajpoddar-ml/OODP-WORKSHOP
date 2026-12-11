package week2;

public class Qn3 {
	static class Animal {
		void sound() {
			System.out.println("Animal makes a sound");
		}
	}

	static class Dog extends Animal {
		@Override
		void sound() {
			System.out.println("Bark");
		}
	}

	static class Cat extends Animal {
		@Override
		void sound() {
			System.out.println("Meow");
		}
	}

	public static void main(String[] args) {
		Dog dog = new Dog();
		Cat cat = new Cat();
		dog.sound();
		cat.sound();
	}
}
