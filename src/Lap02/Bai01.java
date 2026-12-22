package Lap02;

import java.util.Scanner;

public class Bai01 {
	public static void main(String[] args) {
//		Bài 1: Cho phương trình ax + b = 0
//				Viết chương trình nhập vào 2 số nguyên a và b. Tính toán nghiệm của phương trình
//				trên
//				Gợi ý:
//				- Nếu a = 0, b = 0 => thông báo "phương trình có vô số nghiệm"
//				- Nếu a = 0, b # 0 => thông báo "phương trình vô nghiệm"
//				- Còn lại: x = -b/a => thông báo x = ?
		System.out.println("Giai phuong trinh ax + b = 0");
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
		sc.close();
	}
}
