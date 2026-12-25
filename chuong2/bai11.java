package chuong2;

import java.util.Scanner;

class SanPham3 {
    private String maSanPham;
    private String tenSanPham;
    private double donGia;
    private int soLuongTonKho;

    public SanPham3() {
    }

    public SanPham3(String maSanPham, String tenSanPham,
                   double donGia, int soLuongTonKho) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        setDonGia(donGia);
        setSoLuongTonKho(soLuongTonKho);
    }

    public String getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia > 0) {
            this.donGia = donGia;
        } else {
            System.out.println("Don gia phai lon hon 0!");
        }
    }

    public int getSoLuongTonKho() {
        return soLuongTonKho;
    }

    public void setSoLuongTonKho(int soLuongTonKho) {
        if (soLuongTonKho >= 0) {
            this.soLuongTonKho = soLuongTonKho;
        } else {
            System.out.println("So luong ton kho khong hop le!");
        }
    }

    public double tinhTongGiaTriTonKho() {
        return donGia * soLuongTonKho;
    }

    // Ban hang
    public void banHang(int soLuongBan) {
        if (soLuongBan > 0 && soLuongBan <= soLuongTonKho) {
            soLuongTonKho -= soLuongBan;
            System.out.println("Ban hang thanh cong!");
        } else {
            System.out.println("Het hang hoac so luong ban khong hop le!");
        }
    }

    public void hienThiThongTin() {
        System.out.println("Ma san pham: " + maSanPham);
        System.out.println("Ten san pham: " + tenSanPham);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong ton kho: " + soLuongTonKho);
        System.out.println("Tong gia tri ton kho: "
                + tinhTongGiaTriTonKho());
    }
}

public class bai11 {
    public static void main(String[] args) {

        SanPham3 sp1 = new SanPham3("SP01", "Laptop", 15000000, 10);

        System.out.println("THONG TIN SAN PHAM:");
        sp1.hienThiThongTin();

        System.out.println("\nBAN HANG:");
        sp1.banHang(3);

        System.out.println("\nTHONG TIN SAU KHI BAN:");
        sp1.hienThiThongTin();
    }
}
