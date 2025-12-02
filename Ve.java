public class Ve {
    private String maVe;
    private SuatChieu suatChieu;
    private KhachHang khachHang;
    private Ghe ghe;
    private double giaTien;
    private ThanhToan thanhToan;

    public Ve(String maVe, SuatChieu suatChieu, KhachHang khachHang, Ghe ghe, double giaTien) {
        this.maVe = maVe;
        this.suatChieu = suatChieu;
        this.khachHang = khachHang;
        this.ghe = ghe;
        this.giaTien = giaTien;
        this.thanhToan = null;
    }
    
    public ThanhToan thucHienThanhToan(String phuongThuc) {
        ThanhToan tt = new ThanhToan("TT" + maVe, this, phuongThuc, giaTien);
        this.thanhToan = tt;
        return tt;
    }
    
    // Getters
    public String getMaVe() { return maVe; }
    public SuatChieu getSuatChieu() { return suatChieu; }
    public KhachHang getKhachHang() { return khachHang; }
    public Ghe getGhe() { return ghe; }
    public double getGiaTien() { return giaTien; }
    public ThanhToan getThanhToan() { return thanhToan; }

    // Setters
    public void setMaVe(String maVe) { this.maVe = maVe; }
    public void setSuatChieu(SuatChieu suatChieu) { this.suatChieu = suatChieu; }
    public void setKhachHang(KhachHang khachHang) { this.khachHang = khachHang; }
    public void setGhe(Ghe ghe) { this.ghe = ghe; }
    public void setGiaTien(double giaTien) { this.giaTien = giaTien; }
    public void setThanhToan(ThanhToan thanhToan) { this.thanhToan = thanhToan; }
}