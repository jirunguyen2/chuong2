package chuong2;

import java.util.Scanner;

public class bai5 {
    int Dai;
    int Rong;
    
    public bai5() {
        this.Dai = 0;
        this.Rong = 0;
    }
    public bai5(int dai, int rong) {
        this.Dai = dai;
        this.Rong = rong;
    }
    void nhap_bai5(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap chieu dai: ");
        this.Dai = sc.nextInt();
        System.out.println("Nhap chieu rong: ");
        this.Rong = sc.nextInt();
    }
    int dientich(){
        return this.Dai * this.Rong;
    }
    void isSquare() {
        if (this.Dai == this.Rong) {
          System.out.println("Ban vua nhap hinh vuong");
        } else {
            System.out.println("Ban cua nhap hinh chu nhat");  
        }
    }
    public static void main(String[] args) {
        bai5 hcn1 = new bai5();
        hcn1.nhap_bai5();
        hcn1.isSquare();
        System.out.println("Dien tich HCN la: "+ hcn1.dientich());
    }
}
