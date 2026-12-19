package hocdanIT;

import java.util.Scanner;

public class HelloWorld {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Your name: ");
		String name = sc.nextLine();
		System.out.println("Your age: ");
		int age = sc.nextInt();
		System.out.println("My name is: " + name + ", age = " + age);
		sc.close();
	}
}
