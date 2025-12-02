import java.util.ArrayList;
import java.util.List;

public class SuatChieu {
    private String maSuatChieu;
    private Phim phim;
    private PhongChieu phongChieu;
    private String thoiGianChieu;
    private double giaVeCoBan;
    private List<Ve> danhSachVe;

    public SuatChieu(String maSuatChieu, Phim phim, PhongChieu phongChieu, String thoiGianChieu, double giaVeCoBan) {
        this.maSuatChieu = maSuatChieu;
        this.phim = phim;
        this.phongChieu = phongChieu;
        this.thoiGianChieu = thoiGianChieu;
        this.giaVeCoBan = giaVeCoBan;
        this.danhSachVe = new ArrayList<>();
    }
    
    public Ve banVe(KhachHang kh, Ghe ghe) {
        if (!phim.kiemTraDieuKienXem(kh)) {
            System.out.println("Khach hang " + kh.getTen() + " khong du dieu kien xem phim này (Tuoi: " + kh.getTuoi() + ").");
            return null;
        }

        if (ghe.isDaDat()) {
            System.out.println("Ghe " + ghe.getMaGhe() + " đa co nguoi dat.");
            return null;
        }

        ghe.setDaDat(true);
        double tongTien = giaVeCoBan;
        
        Ve veMoi = new Ve("V" + (danhSachVe.size() + 1), this, kh, ghe, tongTien);
        danhSachVe.add(veMoi);
        return veMoi;
    }
    
    // Getters
    public String getMaSuatChieu() { return maSuatChieu; }
    public Phim getPhim() { return phim; }
    public PhongChieu getPhongChieu() { return phongChieu; }
    public String getThoiGianChieu() { return thoiGianChieu; }
    public double getGiaVeCoBan() { return giaVeCoBan; }
    public List<Ve> getDanhSachVe() { return danhSachVe; }

    // Setters
    public void setMaSuatChieu(String maSuatChieu) { this.maSuatChieu = maSuatChieu; }
    public void setPhim(Phim phim) { this.phim = phim; }
    public void setPhongChieu(PhongChieu phongChieu) { this.phongChieu = phongChieu; }
    public void setThoiGianChieu(String thoiGianChieu) { this.thoiGianChieu = thoiGianChieu; }
    public void setGiaVeCoBan(double giaVeCoBan) { this.giaVeCoBan = giaVeCoBan; }
    public void setDanhSachVe(List<Ve> danhSachVe) { this.danhSachVe = danhSachVe; }
}