
package chuong2;

class NhanVien {

    private String maNhanVien;
    private String hoTen;
    private double luongCoBan;
    private int soNgayCong;

    public NhanVien() {
        maNhanVien = "";
        hoTen = "";
        luongCoBan = 1.0;
        soNgayCong = 0;
    }


    public NhanVien(String maNhanVien, String hoTen,
            double luongCoBan, int soNgayCong) {

        this.maNhanVien = maNhanVien;
        this.hoTen = hoTen;
        setLuongCoBan(luongCoBan);
        setSoNgayCong(soNgayCong);
    }

    public String getMaNhanVien() {
        return maNhanVien;
    }

    public void setMaNhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luongCoBan) {
        if (luongCoBan > 0) {
            this.luongCoBan = luongCoBan;
        }
    }

    public int getSoNgayCong() {
        return soNgayCong;
    }

    public void setSoNgayCong(int soNgayCong) {
        if (soNgayCong >= 0 && soNgayCong <= 31) {
            this.soNgayCong = soNgayCong;
        }
    }

    public double tinhLuongThucLinh() {
        return luongCoBan * soNgayCong / 26;
    }

    public void hienthi() {
        System.out.println("Ma nhan vien: " + maNhanVien);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Luong co ban: " + luongCoBan);
        System.out.println("So ngay cong: " + soNgayCong);
        System.out.println("Luong thuc linh: " + tinhLuongThucLinh());
    }
}

public class bai13 {
    public static void main(String[] args) {

        NhanVien nv1 = new NhanVien(
                "NV01", "Nguyen Van An", 10000000, 26
        );

        NhanVien nv2 = new NhanVien(
                "NV02", "Tran Van Binh", 8000000, 22
        );

        System.out.println("THONG TIN NHAN VIEN 1:");
        nv1.hienthi();

        System.out.println("\nTHONG TIN NHAN VIEN 2:");
        nv2.hienthi();
    }
}