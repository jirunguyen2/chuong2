package chuong2;

import java.util.Scanner;

public class demo {
    String hoTen;
    int tuoi;

    public demo(){
        System.out.println("Tien Manh");
    }
    public demo(String hoTen, int tuoi){
        this.hoTen = hoTen;
        this.tuoi=tuoi;
    }
    void nhap(){
        Scanner sc = new Scanner(System.in);
        this.hoTen = sc.nextLine();
        this.tuoi = sc.nextInt();
    }
    void hienthi(){
        System.out.println("Ho ten la: "+this.hoTen+", tuoi la: "+this.tuoi);
    }
    public static void main(String[] args) {
        demo d1 = new demo();
        d1.nhap();
        d1.hienthi();
    }
}
