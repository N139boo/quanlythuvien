package BT_8_12;

import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double Thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.Thue = thue;
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap thue: ");
        Thue = sc.nextDouble();
        sc.nextLine();
    }

    @Override
    public double tinhThanhTien() {
        return SoLuong * DonGia + Thue;
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.printf(" | Thue: %10.2f\n", Thue);
    }
}