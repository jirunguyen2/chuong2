package chuong2;

import java.util.Scanner;

public class bai6 {

    String tenSp;
    double donGia;
    double giamGia;

    void nhap() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ten san pham: ");
        tenSp = sc.nextLine();

        System.out.print("Nhap don gia: ");
        donGia = sc.nextDouble();

        System.out.print("Nhap giam gia: ");
        giamGia = sc.nextDouble();
    }

    double getThueNhapKhau() {
        return donGia * 0.1;
    }

    void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }

    public static void main(String[] args) {
        bai6 sp = new bai6();

        sp.nhap();
        sp.xuat();
    }
}

