public abstract class Nguoi {
    protected String maID;
    protected String ten;
    protected String soDienThoai;

    public Nguoi(String maID, String ten, String soDienThoai) {
        this.maID = maID;
        this.ten = ten;
        this.soDienThoai = soDienThoai;
    }

    public abstract void hienThiThongTin();

    // Getters
    public String getMaID() { return maID; }
    public String getTen() { return ten; }
    public String getSoDienThoai() { return soDienThoai; }

    // Setters
    public void setMaID(String maID) { this.maID = maID; }
    public void setTen(String ten) { this.ten = ten; }
    public void setSoDienThoai(String soDienThoai) { this.soDienThoai = soDienThoai; }
}