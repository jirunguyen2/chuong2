
package chuong2;

import java.util.Scanner;

class SanPham8 {
    String tenSp;
    double donGia;
    double giamGia;

    public SanPham8(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    public SanPham8(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    private double getThueThuNhap() {
        return donGia * 0.1;
    }

    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue thu nhap: " + getThueThuNhap());
    }
}

public class bai8 {
    public static void main(String[] args) {

        // Tao 2 san pham
        SanPham8 sp1 = new SanPham8("Laptop", 15000000, 500000);
        SanPham8 sp2 = new SanPham8("Chuot", 200000);

        System.out.println("THONG TIN SAN PHAM 1:");
        sp1.xuat();

        System.out.println("\nTHONG TIN SAN PHAM 2:");
        sp2.xuat();
    }
}