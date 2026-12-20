package week3;

public class ImmutableNameDemo {
	public static void main(String[] args) {
		Name personName = new Name("Aarav", "Sharma");
		System.out.println("First Name: " + personName.getFirstName());
		System.out.println("Last Name: " + personName.getLastName());
		System.out.println("Full Name: " + personName);

		Name anotherName = new Name("Rohan", "Thapa");
		System.out.println("Original remains unchanged: " + personName);
		System.out.println("New Name object: " + anotherName);
	}
}
