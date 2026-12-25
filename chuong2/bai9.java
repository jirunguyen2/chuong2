package chuong2;

import java.util.Scanner;

class sanpham2 {
    private String tenSp;
    private double donGia;
    private double giamGia;

    public String getTenSp() {
        return this.tenSp;
    }

    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;
    }

    public double getDonGia() {
        return this.donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public double getGiamGia() {
        return this.giamGia;
    }

    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }

    public sanpham2(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    public sanpham2(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    private double getThueThuNhap() {
        return donGia * 0.1;
    }

    public void xuat() {
        System.out.println("Ten san pham: " + getTenSp());
        System.out.println("Don gia: " + getDonGia());
        System.out.println("Giam gia: " + getGiamGia());
        System.out.println("Thue thu nhap: " + getThueThuNhap());
    }
}

public class bai9 {
    public static void main(String[] args) {

        sanpham2 sp1 = new sanpham2("Laptop", 15000000, 500000);
        sanpham2 sp2 = new sanpham2("Chuot", 200000);

        System.out.println("THONG TIN SAN PHAM 1:");
        sp1.xuat();

        System.out.println("\nTHONG TIN SAN PHAM 2:");
        sp2.xuat();

        sp1.setTenSp("Laptop Dell");
        sp1.setDonGia(18000000);

        System.out.println("\nSAU KHI THAY DOI:");
        sp1.xuat();
    }
}
