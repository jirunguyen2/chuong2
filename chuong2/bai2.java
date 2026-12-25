package chuong2;

import java.util.Scanner;

public class bai2 {
String hoTen;
    String canCuoc;

    public bai2() {
        this.hoTen = "";
        this.canCuoc = "";
    }

    void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ho ten: ");
        this.hoTen = sc.nextLine();
        System.out.print("Nhap can cuoc cong dan: ");
        this.canCuoc = sc.nextLine();
    }

    void hienthi() {
        System.out.println("Ho ten la: " + this.hoTen);
        System.out.println("Can cuoc cong dan la: " + this.canCuoc);
    }
    public static void main(String[] args) {

        bai2 e1 = new bai2();
        e1.nhap();
        e1.hienthi();
    }
}
