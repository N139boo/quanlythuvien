import java.util.ArrayList;

class KhongTimThaySachException extends Exception {
    public KhongTimThaySachException(String msg) { super(msg); }
}

class DuLieuKhongHopLeException extends Exception {
    public DuLieuKhongHopLeException(String msg) { super(msg); }
}

class DSSach {
    private ArrayList<SachC2> ds = new ArrayList<>();

    public void them(SachC2 s) throws DuLieuKhongHopLeException {
        if (s.getDonGia() < 0 || s.getSoLuong() <= 0) {
            throw new DuLieuKhongHopLeException("Gia hoac so luong khong hop le!");
        }
        ds.add(s);
    }

    public SachC2 timTheoViTri(int index) throws KhongTimThaySachException {
        if (index < 0 || index >= ds.size()) {
            throw new KhongTimThaySachException("Khong tim thay sach o vi tri " + index);
        }
        return ds.get(index);
    }

    public void xoa(int index) throws KhongTimThaySachException {
        timTheoViTri(index);
        ds.remove(index);
    }

    public void hienThi() {
        for (int i = 0; i < ds.size(); i++) {
            System.out.println(i + ". " + ds.get(i));
        }
    }

    public double tongTien() {
        double tong = 0;
        for (SachC2 s : ds) tong += s.tinhThanhTien();
        return tong;
    }

    public double trungBinhGiaSTK() {
        double tong = 0;
        int dem = 0;
        for (SachC2 s : ds) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }
        return dem == 0 ? 0 : tong / dem;
    }
}

public class MainC3 {
    public static void main(String[] args) {
        DSSach ql = new DSSach();
        try {
            ql.them(new SachGiaoKhoa("SGK1", "Toan 12", 20000, 3, true));
            ql.them(new SachThamKhao("STK1", "Java OOP", 100000, 1, 0.1));
            ql.hienThi();
            System.out.println("Tong tien: " + ql.tongTien());
            System.out.println("TB don gia STK: " + ql.trungBinhGiaSTK());

            ql.xoa(5); // cố tình test lỗi không tìm thấy
        } catch (Exception e) {
            System.out.println("Bat loi: " + e.getMessage());
        }
    }
}