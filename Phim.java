public abstract class Phim {
    protected String maPhim;
    protected String tenPhim;
    protected int thoiLuong;
    protected String daoDien;

    public Phim(String maPhim, String tenPhim, int thoiLuong, String daoDien) {
        this.maPhim = maPhim;
        this.tenPhim = tenPhim;
        this.thoiLuong = thoiLuong;
        this.daoDien = daoDien;
    }

    public abstract boolean kiemTraDieuKienXem(KhachHang khachHang);

    @Override
    public String toString() {
        return "Ma: " + maPhim + ", Ten: " + tenPhim + ", Thoi luong: " + thoiLuong + " phut";
    }
    
    // Getters
    public String getMaPhim() { return maPhim; }
    public String getTenPhim() { return tenPhim; }
    public int getThoiLuong() { return thoiLuong; }
    public String getDaoDien() { return daoDien; }

    // Setters
    public void setMaPhim(String maPhim) { this.maPhim = maPhim; }
    public void setTenPhim(String tenPhim) { this.tenPhim = tenPhim; }
    public void setThoiLuong(int thoiLuong) { this.thoiLuong = thoiLuong; }
    public void setDaoDien(String daoDien) { this.daoDien = daoDien; }
}