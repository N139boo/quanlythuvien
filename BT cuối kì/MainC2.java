    import java.util.ArrayList;

interface ITinhTien {
    double tinhThanhTien();
}

abstract class SachC2 implements ITinhTien {
    private String maSach;
    private String tenSach;
    private double donGia;
    private int soLuong;

    public SachC2(String maSach, String tenSach, double donGia, int soLuong) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public double getDonGia() { return donGia; }
    public int getSoLuong() { return soLuong; }

    @Override
    public String toString() {
        return maSach + " | " + tenSach + " | Gia: " + donGia + " | SL: " + soLuong + " | Tien: " + tinhThanhTien();
    }
}

class SachGiaoKhoa extends SachC2 {
    private boolean moi;

    public SachGiaoKhoa(String maSach, String tenSach, double donGia, int soLuong, boolean moi) {
        super(maSach, tenSach, donGia, soLuong);
        this.moi = moi;
    }

    @Override
    public double tinhThanhTien() {
        return moi ? getSoLuong() * getDonGia() : getSoLuong() * getDonGia() * 0.5;
    }
}

class SachThamKhao extends SachC2 {
    private double thue;

    public SachThamKhao(String maSach, String tenSach, double donGia, int soLuong, double thue) {
        super(maSach, tenSach, donGia, soLuong);
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() * (1 + thue);
    }
}

public class MainC2 {
    public static void main(String[] args) {
        ArrayList<SachC2> ds = new ArrayList<>();
        ds.add(new SachGiaoKhoa("SGK1", "Toan 12", 20000, 3, true));
        ds.add(new SachGiaoKhoa("SGK2", "Van 12", 20000, 2, false));
        ds.add(new SachThamKhao("STK1", "Java OOP", 100000, 1, 0.1));

        double tong = 0;
        for (SachC2 s : ds) {
            System.out.println(s);
            tong += s.tinhThanhTien();
        }
        System.out.println("Tong tien: " + tong);
    }
}