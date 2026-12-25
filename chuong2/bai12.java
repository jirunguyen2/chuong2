
package chuong2;

class HinhChuNhat {

    private double chieuDai = 1.0;
    private double chieuRong = 1.0;

    public HinhChuNhat() {
    }

    public HinhChuNhat(double chieuDai, double chieuRong) {
        setChieuDai(chieuDai);
        setChieuRong(chieuRong);
    }

    public double getChieuDai() {
        return chieuDai;
    }

    public void setChieuDai(double chieuDai) {
        if (chieuDai > 0) {
            this.chieuDai = chieuDai;
        }
    }

    public double getChieuRong() {
        return chieuRong;
    }

    public void setChieuRong(double chieuRong) {
        if (chieuRong > 0) {
            this.chieuRong = chieuRong;
        }
    }

    public double tinhChuVi() {
        return (chieuDai + chieuRong) * 2;
    }

    public double tinhDienTich() {
        return chieuDai * chieuRong;
    }

    public boolean kiemTraHinhVuong() {
        return chieuDai == chieuRong;
    }
}

public class bai12 {
    public static void main(String[] args) {

        HinhChuNhat hcn1 = new HinhChuNhat();

        HinhChuNhat hcn2 = new HinhChuNhat(5.0, 3.0);

        System.out.println("HINH CHU NHAT 1:");
        System.out.println("Chieu dai: " + hcn1.getChieuDai());
        System.out.println("Chieu rong: " + hcn1.getChieuRong());
        System.out.println("Chu vi: " + hcn1.tinhChuVi());
        System.out.println("Dien tich: " + hcn1.tinhDienTich());
        System.out.println("La hinh vuong: " + hcn1.kiemTraHinhVuong());

        System.out.println("\nHINH CHU NHAT 2:");
        System.out.println("Chieu dai: " + hcn2.getChieuDai());
        System.out.println("Chieu rong: " + hcn2.getChieuRong());
        System.out.println("Chu vi: " + hcn2.tinhChuVi());
        System.out.println("Dien tich: " + hcn2.tinhDienTich());
        System.out.println("La hinh vuong: " + hcn2.kiemTraHinhVuong());
    }
}
