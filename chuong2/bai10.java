package chuong2;

class SinhVien1 {
    private String maSinhVien;
    private String hoTen;
    private int tuoi;
    private double diemTrungBinh;

    public SinhVien1() {
    }

    public SinhVien1(String maSinhVien, String hoTen, int tuoi, double diemTrungBinh) {
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        setTuoi(tuoi);
        setDiemTrungBinh(diemTrungBinh);
    }

    public String getMaSinhVien() {
        return maSinhVien;
    }

    public void setMaSinhVien(String maSinhVien) {
        this.maSinhVien = maSinhVien;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        if (tuoi >= 18 && tuoi <= 100) {
            this.tuoi = tuoi;
        } else {
            System.out.println("Tuoi khong hop le!");
        }
    }

    public double getDiemTrungBinh() {
        return diemTrungBinh;
    }

    public void setDiemTrungBinh(double diemTrungBinh) {
        if (diemTrungBinh >= 0 && diemTrungBinh <= 10) {
            this.diemTrungBinh = diemTrungBinh;
        } else {
            System.out.println("Diem trung binh khong hop le!");
        }
    }

    public String xepLoaiHocLuc() {
        if (diemTrungBinh >= 8) {
            return "Gioi";
        } else if (diemTrungBinh >= 6.5) {
            return "Kha";
        } else if (diemTrungBinh >= 5) {
            return "Trung binh";
        } else {
            return "Yeu";
        }
    }

    public void hienThiThongTin() {
        System.out.println("Ma sinh vien: " + maSinhVien);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Tuoi: " + tuoi);
        System.out.println("Diem trung binh: " + diemTrungBinh);
        System.out.println("Hoc luc: " + xepLoaiHocLuc());
    }
}

public class bai10 {
    public static void main(String[] args) {

        SinhVien1 sv1 = new SinhVien1("SV01", "Nguyen Van An", 20, 8.5);

        SinhVien1 sv2 = new SinhVien1();
        sv2.setMaSinhVien("SV02");
        sv2.setHoTen("Tran Van Binh");
        sv2.setTuoi(19);
        sv2.setDiemTrungBinh(6.5);

        System.out.println("THONG TIN SINH VIEN 1:");
        sv1.hienThiThongTin();

        System.out.println("\nTHONG TIN SINH VIEN 2:");
        sv2.hienThiThongTin();
    }
}