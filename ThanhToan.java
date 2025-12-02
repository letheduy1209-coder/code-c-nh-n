public class ThanhToan {
    private String maThanhToan;
    private Ve ve;
    private String phuongThuc;
    private double soTien;
    private String ngayThanhToan;

    public ThanhToan(String maThanhToan, Ve ve, String phuongThuc, double soTien) {
        this.maThanhToan = maThanhToan;
        this.ve = ve;
        this.phuongThuc = phuongThuc;
        this.soTien = soTien;
        this.ngayThanhToan = java.time.LocalDateTime.now().toString();
    }
    
    // Getters
    public String getMaThanhToan() { return maThanhToan; }
    public Ve getVe() { return ve; }
    public String getPhuongThuc() { return phuongThuc; }
    public double getSoTien() { return soTien; }
    public String getNgayThanhToan() { return ngayThanhToan; }

    // Setters
    public void setMaThanhToan(String maThanhToan) { this.maThanhToan = maThanhToan; }
    public void setVe(Ve ve) { this.ve = ve; }
    public void setPhuongThuc(String phuongThuc) { this.phuongThuc = phuongThuc; }
    public void setSoTien(double soTien) { this.soTien = soTien; }
    public void setNgayThanhToan(String ngayThanhToan) { this.ngayThanhToan = ngayThanhToan; }
}