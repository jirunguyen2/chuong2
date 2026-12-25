package chuong2;

import java.util.Scanner;

public class bai1 {
    int x;
    int y;
    public bai1() {
        this.x = 0;
        this.y = 0;
    }
    public void khoigan(int a,int b) {
        this.x = a;
        this.y = b;
    }
    public void dichuyen(int dx,int dy) {
        this.x += dx;
        this.y += dy;
    }
    void hienthi(){
        System.out.println("toa do: ");
        System.out.println("(x, y) = (" + this.x + " , " + this.y + ")");
    }
    public static void main(String[] args) {
        bai1 p1 = new bai1();
        p1.hienthi();
        p1.khoigan(3, 5);
        p1.hienthi();
        p1.dichuyen(2, 5);
        p1.hienthi();
    }
}
