public class Sach {
    private String maSach;
    private String tenSach;
    private double donGia;
    private int soLuong;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, double donGia, int soLuong) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) { this.maSach = maSach; }

    public String getTenSach() { return tenSach; }
    public void setTenSach(String tenSach) { this.tenSach = tenSach; }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) { this.donGia = donGia; }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    public void hienThi() {
        System.out.println(maSach + " - " + tenSach + " - " + donGia + " - " + soLuong);
    }

    public static void main(String[] args) {
        Sach s1 = new Sach("S01", "Lap trinh Java", 50000, 2);
        s1.hienThi();
    }
}