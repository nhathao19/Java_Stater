package hocdanIT;

import java.util.Scanner;

public class Lap01 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Your name: ");
		String name = sc.nextLine();
		System.out.println("Your age: ");
		double age = sc.nextDouble();
		System.out.println("My name is: " + name + ", age = " + age);

		System.out.println("Chieu dai: ");
		double a = sc.nextDouble();
		System.out.println("Chieu rong: ");
		double b = sc.nextDouble();
		double P = (a + b) * 2;
		double S = a * b;
		System.out.println("Chu vi hinh chu nhat= " + P);
		System.out.println("Dien tich hinh chu nhat= " + S);
		System.out.println("Canh nho nhat= " + Math.min(a, b));

		System.out.println("Canh: ");
		double d = sc.nextDouble();
		System.out.println("The tich = " + Math.pow(d, 3));
		sc.close();
	}
}
