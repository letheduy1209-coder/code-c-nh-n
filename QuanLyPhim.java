import java.util.ArrayList;
import java.util.List;

public class QuanLyPhim implements IReadWrite {
    private List<Phim> danhSachPhim;

    public QuanLyPhim() {
        this.danhSachPhim = new ArrayList<>();
    }

    public void themPhim(Phim phim) {
        danhSachPhim.add(phim);
    }

    public void hienThiDanhSachPhim() {
        System.out.println("\n--- DANH SACH PHIM ---");
        for (Phim phim : danhSachPhim) {
            System.out.println(phim.toString());
        }
    }
    
    // Getters
    public List<Phim> getDanhSachPhim() { return danhSachPhim; }

    // Setters
    public void setDanhSachPhim(List<Phim> danhSachPhim) { this.danhSachPhim = danhSachPhim; }

  @Override
    public void docDuLieu(String tenFile) { // ĐÃ THÊM THAM SỐ tenFile
        System.out.println("Đang đọc dữ liệu phòng chiếu từ: " + tenFile + " (chưa triển khai chi tiết)...");
    }

    @Override
    public void ghiDuLieu(String tenFile) { // ĐÃ THÊM THAM SỐ tenFile
        System.out.println("Đang ghi dữ liệu phòng chiếu vào: " + tenFile + " (chưa triển khai chi tiết)...");
    }
}