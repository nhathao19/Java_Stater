package Lap02;

import java.util.Scanner;

public class Bai03 {
	public static void main(String[] args) {
//		Bài 3: Viết chương trình tính số tiền điện (in kết quả ra console)
//		Yêu cầu: nhập vào số điện, sau đấy tính số tiền dựa vào quy luật sau:
//		- Nếu số điện sử dụng từ 0 tới 100, giá mỗi số điện là 1000
//		- Từ số điện 101 (tức là > 100), giá mỗi số điện là 1500
//
//		Gợi ý:
//		- Nếu số điện <= 100 => số tiền = số điện x 1000
//		- Nếu số điện > 100
//		=> số tiền = 100 * 1000 + (số điện - 100) * 1500
		Scanner sc = new Scanner(System.in);

		System.out.print("Nhap so dien: ");
		int soDien = sc.nextInt();

		if (soDien >= 0 && soDien <= 100) {
			System.out.print("Tien dien cua ban la: " + (soDien * 1000) + (" VNĐ"));
		} else {
			int tienDien = 100 * 1000 + (soDien - 100) * 1500;
			System.out.print("Tien dien cua ban la: " + tienDien + (" VNĐ"));
		}

		sc.close();
		return;
	}
}
