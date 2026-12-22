package Lap02;

import java.util.Scanner;

public class Bai04 {

	public static void bai01() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap a: ");
		int a = sc.nextInt();
		System.out.println("Nhap b: ");
		int b = sc.nextInt();
		if (a == 0 && b == 0) {
			System.out.println("Phuong trinh co vo so nghiem");
		} else if (a == 0 && b != 0) {
			System.out.println("Phuong trinh vo nghiem");
		} else {
			float x = -b / a;
			System.out.println("x = " + x);
		}
		System.out.print("Đã xong");
		sc.close();
	}

	public static void bai02() {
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

	}

	public static void bai03() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Nhap so dien: ");
		int soDien = sc.nextInt();

		if (soDien >= 0 && soDien <= 100) {
			System.out.println("Tien dien cua ban la: " + (soDien * 1000) + (" VNĐ"));
		} else if (soDien > 100) {
			int tienDien = 100 * 1000 + (soDien - 100) * 1500;
			System.out.println("Tien dien cua ban la: " + tienDien + (" VNĐ"));
		} else {
			System.out.println("So dien không hợp lệ hãy nhập lại");
		}
		System.out.print("Đã xong");
		sc.close();
	}

	public static void main(String[] args) {
//	Bài 4: Viết chương trình tổ chức menu:
//
//		System.out.println(">> LỰA CHỌN TÍNH NĂNG <<");
//		System.out.println("++ ----------------------------------------- ++");
//		System.out.println("| 1. Giải phương trình bậc nhất |");
//		System.out.println("| 2. Giải phương trình bậc hai |");
//		System.out.println("| 3. Tính số tiền điện |");
//		System.out.println("| 4. Kết thúc |");
//		System.out.println("++ ------------------ ++");
//
//		Yêu cầu:
//		- Khi nhập vào "tính năng", sẽ thực hiện theo 3 bài tập đã làm ở trên

		System.out.println(">> LỰA CHỌN TÍNH NĂNG <<");
		System.out.println("++ ----------------------------------------- ++");
		System.out.println("| 1. Giải phương trình bậc nhất |");
		System.out.println("| 2. Giải phương trình bậc hai  |");
		System.out.println("| 3. Tính số tiền điện          |");
		System.out.println("| 4. Kết thúc                   |");
		System.out.println("++ ----------------------------------------- ++");

		Scanner sc = new Scanner(System.in);
		int choice = sc.nextInt();
		switch (choice) {
		case 1: {
			bai01();
			break;
		}
		case 2: {
			bai02();
			break;
		}
		case 3: {
			bai03();
			break;
		}
		default:
			System.out.print("Đã kết thúc");
			System.exit(0);
		}

	}
}
