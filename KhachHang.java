public class KhachHang extends Nguoi {
    private int diemTichLuy;
    private int tuoi;

    public KhachHang(String maID, String ten, String soDienThoai, int diemTichLuy, int tuoi) {
        super(maID, ten, soDienThoai);
        this.diemTichLuy = diemTichLuy;
        this.tuoi = tuoi;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Ma KH: " + maID + ", Ten: " + ten + ", Tuoi: " + tuoi + ", Điem TL: " + diemTichLuy);
    }
    public String toDataLine() {
        return maID + "," + ten + "," + soDienThoai + "," + diemTichLuy + "," + tuoi;
    }
    
    // Getters
    public int getDiemTichLuy() { return diemTichLuy; }
    public int getTuoi() { return tuoi; }

    // Setters
    public void setDiemTichLuy(int diemTichLuy) { this.diemTichLuy = diemTichLuy; }
    public void setTuoi(int tuoi) { this.tuoi = tuoi; }
}