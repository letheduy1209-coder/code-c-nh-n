import java.util.ArrayList;
import java.util.List;
import java.io.*;

public class QuanLyKhachHang implements IReadWrite {
    private List<KhachHang> danhSachKhachHang;

    public QuanLyKhachHang() {
        this.danhSachKhachHang = new ArrayList<>();
    }

    public void themKhachHang(KhachHang kh) {
        this.danhSachKhachHang.add(kh);
    }

    public KhachHang timKhachHangTheoID(String id) {
        for (KhachHang kh : danhSachKhachHang) {
            if (kh.getMaID().equalsIgnoreCase(id)) {
                return kh;
            }
        }
        return null;
    }
    
    // Getters/Setters 
    public List<KhachHang> getDanhSachKhachHang() { return danhSachKhachHang; }
    public void setDanhSachKhachHang(List<KhachHang> danhSachKhachHang) { this.danhSachKhachHang = danhSachKhachHang; }

    @Override
    public void docDuLieu(String tenFile) {
        danhSachKhachHang.clear();
        System.out.println("Đang doc du lieu khach hang tu: " + tenFile + "...");
        try (BufferedReader br = new BufferedReader(new FileReader(tenFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    try {
                        String maID = parts[0].trim();
                        String ten = parts[1].trim();
                        String sdt = parts[2].trim();
                        int diem = Integer.parseInt(parts[3].trim());
                        int tuoi = Integer.parseInt(parts[4].trim());
                        
                        KhachHang kh = new KhachHang(maID, ten, sdt, diem, tuoi);
                        danhSachKhachHang.add(kh);
                    } catch (NumberFormatException e) {
                        System.err.println("Loi dinh dang so (diem/Tuoi) o dong: " + line);
                    }
                } else {
                    System.err.println("Loi dinh dang (Thieu/Thua truong) o dong: " + line);
                }
            }
            System.out.println("Doc thanh cong " + danhSachKhachHang.size() + " khach hang.");
        } catch (FileNotFoundException e) {
            System.err.println("Khong tim thay file: " + tenFile + ". Se su dung du lieu mau.");
        } catch (IOException e) {
            System.err.println("Loi khi doc file: " + e.getMessage());
        }
    }

    @Override
    public void ghiDuLieu(String tenFile) {
        System.out.println("Dang ghi du lieu khach hang vao: " + tenFile + "...");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (KhachHang kh : danhSachKhachHang) {
                bw.write(kh.toDataLine());
                bw.newLine();
            }
            System.out.println("Ghi thanh cong " + danhSachKhachHang.size() + " khach hang.");
        } catch (IOException e) {
            System.err.println("Loi khi ghi file: " + e.getMessage());
        }
    }
}