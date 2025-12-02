import java.util.ArrayList;
import java.util.List;

public class QuanLySuatChieu implements IReadWrite {
    private List<SuatChieu> danhSachSuatChieu;

    public QuanLySuatChieu() {
        this.danhSachSuatChieu = new ArrayList<>();
    }

    public void themSuatChieu(SuatChieu sc) {
        danhSachSuatChieu.add(sc);
    }
    
    public SuatChieu timSuatChieuTheoID(String id) {
        for (SuatChieu sc : danhSachSuatChieu) {
            if (sc.getMaSuatChieu().equalsIgnoreCase(id)) {
                return sc;
            }
        }
        return null;
    }

    public void hienThiDanhSachSuatChieu() {
        System.out.println("\n--- DANH SACH SUAT CHIEU ---");
        for (SuatChieu sc : danhSachSuatChieu) {
            String loaiPhim = (sc.getPhim() instanceof PhimNguoiLon) ? "(18+)" : "(TE)";
            System.out.println("Ma SC: " + sc.getMaSuatChieu() + 
                               ", Phim: " + sc.getPhim().getTenPhim() + loaiPhim +
                               ", Phong: " + sc.getPhongChieu().getMaPhong() +
                               ", Gia: " + String.format("%,.0f", sc.getGiaVeCoBan()) + " VND" +
                               ", Thoi gian: " + sc.getThoiGianChieu());
        }
    }

    // Getters
    public List<SuatChieu> getDanhSachSuatChieu() { return danhSachSuatChieu; }

    // Setters
    public void setDanhSachSuatChieu(List<SuatChieu> danhSachSuatChieu) { this.danhSachSuatChieu = danhSachSuatChieu; }

   @Override
    public void docDuLieu(String tenFile) { // ĐÃ THÊM THAM SỐ tenFile
        System.out.println("Đang đọc dữ liệu phòng chiếu từ: " + tenFile + " (chưa triển khai chi tiết)...");
    }

    @Override
    public void ghiDuLieu(String tenFile) { // ĐÃ THÊM THAM SỐ tenFile
        System.out.println("Đang ghi dữ liệu phòng chiếu vào: " + tenFile + " (chưa triển khai chi tiết)...");
    }
}