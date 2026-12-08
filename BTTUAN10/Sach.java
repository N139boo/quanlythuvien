package BT_8_12;

import java.util.Scanner;

public abstract class Sach implements IThanhtien 
{
    protected String MaSach;
    protected String NgayNhap;
    protected double DonGia;
    protected int SoLuong;
    public String NhaXuatBan;

    public Sach() {}

    public Sach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        this.MaSach = maSach;
        this.NgayNhap = ngayNhap;
        this.DonGia = donGia;
        this.SoLuong = soLuong;
        this.NhaXuatBan = nhaXuatBan;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        MaSach = sc.nextLine();
        System.out.print("Nhap ngay nhap (dd/MM/yyyy): ");
        NgayNhap = sc.nextLine();
        System.out.print("Nhap don gia: ");
        DonGia = sc.nextDouble();
        System.out.print("Nhap so luong: ");
        SoLuong = sc.nextInt();
        sc.nextLine();
        System.out.print("Nhap nha xuat ban: ");
        NhaXuatBan = sc.nextLine();
    }

    public void xuat() {
        System.out.printf("Ma: %-8s | Ngay nhap: %-10s | Don gia: %10.2f | SL: %-4d | NXB: %-15s | Thanh tien: %12.2f",
                MaSach, NgayNhap, DonGia, SoLuong, NhaXuatBan, tinhThanhTien());
    }
}