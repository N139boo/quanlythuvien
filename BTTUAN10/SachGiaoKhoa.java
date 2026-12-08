package BT_8_12;

import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String TinhTrang; // "moi" hoac "cu"

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.TinhTrang = tinhTrang;
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap tinh trang (moi/cu): ");
        TinhTrang = sc.nextLine();
    }

    @Override
    public double tinhThanhTien() {
        if (TinhTrang != null && TinhTrang.equalsIgnoreCase("moi")) {
            return SoLuong * DonGia;
        }
        return SoLuong * DonGia * 0.5;
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.printf(" | Tinh trang: %-5s\n", TinhTrang);
    }
}