package BT_8_12;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> dsSach = new ArrayList<>();

        System.out.print("Nhap so luong sach can quan ly: ");
        int n = sc.nextInt();
        sc.nextLine(); // Xoa bo nho dem

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhap thong tin cuon sach thu " + (i + 1) + " ---");
            System.out.print("Chon loai sach (1: Sach Giao Khoa, 2: Sach Tham Khao): ");
            int loai = sc.nextInt();
            sc.nextLine();

            Sach s;
            if (loai == 1) {
                s = new SachGiaoKhoa();
            } 
            else {
                s = new SachThamKhao();
            }

            s.nhap(sc);
            dsSach.add(s);
        }

        // Xuat danh sach va tinh tong thanh tien
        double tongTien = 0;
        System.out.println("\n==================== DANH SACH SACH TRONG THU VIEN ====================");
        for (Sach s : dsSach) {
            s.xuat();
            tongTien += s.tinhThanhTien(); // Tu dong goi tinhThanhTien() cua SGK hoac STK
        }

        System.out.printf("\n=> TONG THANH TIEN TAT CA SACH TRONG THU VIEN: %.2f\n", tongTien);
        sc.close();
    }
}