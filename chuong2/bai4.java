package chuong2;

import java.util.Scanner;

public class bai4 {
String ten;
    double diemToan;
    double diemHoa;

    public bai4(String ten, double diemToan, double diemHoa) {
        this.ten = ten;
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
    }

    double tinhTrungBinh() {
        return (this.diemToan + this.diemHoa) / 2;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ten: ");
        String ten = sc.nextLine();

        System.out.print("Nhap diem Toan: ");
        double diemToan = sc.nextDouble();

        System.out.print("Nhap diem Hoa: ");
        double diemHoa = sc.nextDouble();

        bai4 s1 = new bai4(ten, diemToan, diemHoa);

        System.out.println("Ten hoc sinh: " + s1.ten);
        System.out.println("Diem Toan: " + s1.diemToan);
        System.out.println("Diem Hoa: " + s1.diemHoa);
        System.out.println("Diem trung binh: " + s1.tinhTrungBinh());
    }
}
