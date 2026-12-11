package week2;

public class Qn2 {
	static class Person {
		void displayInfo() {
			System.out.println("Name: Suraj");
		}
	}

	static class Employee extends Person {
		void displayRole() {
			System.out.println("Role: Software Engineer");
		}
	}

	static class Manager extends Employee {
		void displayDepartment() {
			System.out.println("Department: IT");
		}
	}

	public static void main(String[] args) {
		Manager manager = new Manager();
		manager.displayInfo();
		manager.displayRole();
		manager.displayDepartment();
	}
}
