package week1;

import java.util.Scanner;

public class Question9 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the radius of circle: ");
		double r = sc.nextDouble();
		double area = Math.PI * r * r;
		System.out.println("Area of circle: " + area);
		sc.close();
	}
}
