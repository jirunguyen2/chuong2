package chuong2;

import java.util.Scanner;

public class SinhVien {
    String hoTen;
    int maSV;
    
    public SinhVien(){
        System.out.println("Tien Manh");
    }
    public SinhVien(String Hoten, int maSV){
        this.hoTen = hoTen;
        this.maSV=maSV;
    }
    void nhap(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap ho ten: ");
        this.hoTen = sc.nextLine();
        System.out.println("Nhap ma sinh vien: ");
        this.maSV = sc.nextInt();
        sc.nextLine();
    }
    void hienthi()      {
        System.out.println("Ma sv la: " + this.maSV + ", Ho ten la: " + this.hoTen);
    }
    public static void main(String[] args) {
        SinhVien sv1 = new SinhVien();
        sv1.nhap();
        sv1.hienthi();
    }
}
