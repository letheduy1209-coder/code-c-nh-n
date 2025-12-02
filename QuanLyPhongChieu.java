import java.util.ArrayList;
import java.util.List;

public class QuanLyPhongChieu implements IReadWrite {
    private List<PhongChieu> danhSachPhongChieu;

    public QuanLyPhongChieu() {
        this.danhSachPhongChieu = new ArrayList<>();
    }

    public void themPhongChieu(PhongChieu pc) {
        danhSachPhongChieu.add(pc);
    }
    
    public PhongChieu timPhongChieuTheoID(String id) {
        for (PhongChieu pc : danhSachPhongChieu) {
            if (pc.getMaPhong().equalsIgnoreCase(id)) {
                return pc;
            }
        }
        return null;
    }

    // Getters
    public List<PhongChieu> getDanhSachPhongChieu() { return danhSachPhongChieu; }

    // Setters
    public void setDanhSachPhongChieu(List<PhongChieu> danhSachPhongChieu) { this.danhSachPhongChieu = danhSachPhongChieu; }

    @Override
    public void docDuLieu(String tenFile) { // ĐÃ THÊM THAM SỐ tenFile
        System.out.println("Đang đọc dữ liệu phòng chiếu từ: " + tenFile + " (chưa triển khai chi tiết)...");
    }

    @Override
    public void ghiDuLieu(String tenFile) { // ĐÃ THÊM THAM SỐ tenFile
        System.out.println("Đang ghi dữ liệu phòng chiếu vào: " + tenFile + " (chưa triển khai chi tiết)...");
    }
}