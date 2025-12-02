public class NhanVien extends Nguoi {
    private String viTri;
    private double luong;

    public NhanVien(String maID, String ten, String soDienThoai, String viTri, double luong) {
        super(maID, ten, soDienThoai);
        this.viTri = viTri;
        this.luong = luong;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Ma NV: " + maID + ", Ten: " + ten + ", Vi tri: " + viTri + ", Luong: " + luong);
    }

    // Getters
    public String getViTri() { return viTri; }
    public double getLuong() { return luong; }

    // Setters
    public void setViTri(String viTri) { this.viTri = viTri; }
    public void setLuong(double luong) { this.luong = luong; }
}