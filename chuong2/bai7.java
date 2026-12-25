
package chuong2;

import java.util.Scanner;

class SanPham {
    String tenSP;
    double donGia;
    double giamGia;

    void nhap() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ten san pham: ");
        tenSP = sc.nextLine();

        System.out.print("Nhap don gia: ");
        donGia = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap giam gia: ");
        giamGia = Double.parseDouble(sc.nextLine());
    }

    void xuat() {
        System.out.println("Ten san pham: " + tenSP);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
    }
}

public class bai7 {
    public static void main(String[] args) {

        SanPham sp1 = new SanPham();
        SanPham sp2 = new SanPham();

        System.out.println("Nhap san pham 1:");
        sp1.nhap();

        System.out.println("\nNhap san pham 2:");
        sp2.nhap();

        System.out.println("\nThong tin san pham 1:");
        sp1.xuat();

        System.out.println("\nThong tin san pham 2:");
        sp2.xuat();
    }
}