package chuong2;

import java.util.Scanner;

public class bai3 {
int x;
    int y;

    public bai3(int x, int y) {
        this.x = x;
        this.y = y;
    }
    int tinhTong() {
        return this.x + this.y;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap x: ");
        int x = sc.nextInt();
        System.out.print("Nhap y: ");
        int y = sc.nextInt();
        bai3 p1 = new bai3(x, y);

        System.out.println("Tong 2 so la: " + p1.tinhTong());
    }
}
