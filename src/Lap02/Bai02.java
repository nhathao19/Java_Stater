package Lap02;

import java.util.Scanner;

public class Bai02 {
	public static void main(String[] args) {
//		Bài 2: Cho phương trình: ax^2 + bx + c = 0
//				Viết chương trình nhập vào 3 số nguyên a, b, c. Tính toán nghiệm của phương trình
//				trên
//				Gợi ý:
//				- Nếu a = 0 => làm tương tự ví dụ bài 1
//				- Nếu a # 0:
//				- Tính delta = b^2 - 4ac.
//				- Nếu delta < 0 => thông báo "phương trình vô nghiệm"
//				- Nếu delta = 0 => thông báo "nghiệm kép x = -b/(2*a)
//				- Nếu delta > 0 => thông báo có 2 nghiệm riêng biệt
//				x1 = (-b + căn(delta))/(2*a)
//				x2 = (-b - căn(delta))/(2*a)
		Scanner sc = new Scanner(System.in);

		System.out.println("Giai phuong trinh ax^2 + bx + c = 0");

		System.out.print("Nhap a: ");
		int a = sc.nextInt();

		System.out.print("Nhap b: ");
		int b = sc.nextInt();

		System.out.print("Nhap c: ");
		int c = sc.nextInt();

		// Truong hop phuong trinh bac nhat
		if (a == 0) {
			if (b == 0) {
				System.out.println(c == 0 ? "Phuong trinh vo so nghiem" : "Phuong trinh vo nghiem");
			} else {
				System.out.println("Phuong trinh co nghiem x = " + ((double) -c / b));
			}
			sc.close();
			return;
		}

		// Truong hop phuong trinh bac hai
		double delta = (double) b * b - 4 * a * c;

		if (delta < 0) {
			System.out.println("Phuong trinh vo nghiem");
		} else if (delta == 0) {
			double x = -b / (2 * a);
			System.out.println("Phuong trinh co nghiem kep x = " + x);
		} else {
			double sqrtDelta = Math.sqrt(delta);

			double x1 = (-b + sqrtDelta) / (2 * a);
			double x2 = (-b - sqrtDelta) / (2 * a);

			System.out.println("Phuong trinh co 2 nghiem phan biet:");
			System.out.println("x1 = " + x1);
			System.out.println("x2 = " + x2);
		}

		sc.close();
		return;
	}
}
