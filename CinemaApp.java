import java.util.Scanner;

public class CinemaApp {
    private static final String KH_FILE = "KhachHang.txt";
    private static final String PHIM_FILE = "Phim.txt";
    private static final String PHONG_FILE = "PhongChieu.txt";  
    private static final String SUAT_FILE = "SuatChieu.txt";
    
    // Khai báo các lớp quản lý (phải được import hoặc là lớp bên ngoài)
    private static QuanLyPhim qlPhim = new QuanLyPhim();
    private static QuanLyKhachHang qlKhachHang = new QuanLyKhachHang();
    private static QuanLyPhongChieu qlPhongChieu = new QuanLyPhongChieu();
    private static QuanLySuatChieu qlSuatChieu = new QuanLySuatChieu();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        khoiTaoDuLieuMau();

        int luaChon;
        do {
            hienThiMenu();
            System.out.print("Nhap lua chon cua ban: ");
            try {
                luaChon = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                luaChon = -1; 
            }

            switch (luaChon) {
                case 1:
                    qlPhim.hienThiDanhSachPhim();
                    break;
                case 2:
                    qlSuatChieu.hienThiDanhSachSuatChieu();
                    break;
                case 3:
                    thucHienMuaVe();
                    break;
                case 4:
                    System.out.println("\n--- DANH SACH KHACH HANG ---");
                    qlKhachHang.getDanhSachKhachHang().forEach(KhachHang::hienThiThongTin);
                    break;
                case 0:
                    System.out.println("Cam on ban da su dung he thong. tam biet!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le. thu lai");
            }
        } while (luaChon != 0);
    }

    private static void hienThiMenu() {
        System.out.println("\n=================================");
        System.out.println("|    HE THONG QUAN LY RAP PHIM    |");
        System.out.println("=================================");
        System.out.println("1. Xem danh sách Phim");
        System.out.println("2. Xem danh sách Suat Chieu");
        System.out.println("3. Mua Vé");
        System.out.println("4. Xem danh sách Khách Hàng");
        System.out.println("0. Thoát");
        System.out.println("=================================");
    }

    private static void thucHienMuaVe() {
        qlSuatChieu.hienThiDanhSachSuatChieu();
        System.out.print("Nhap ma Suat Chieu (SC) ban muon mua: ");
        String maSC = scanner.nextLine();
        SuatChieu sc = qlSuatChieu.timSuatChieuTheoID(maSC);

        if (sc == null) {
            System.out.println("Ma suat chieu khong ton tai.");
            return;
        }

        System.out.print("Nhap ma Khach Hang (KH) cua ban: ");
        String maKH = scanner.nextLine();
        KhachHang kh = qlKhachHang.timKhachHangTheoID(maKH);

        if (kh == null) {
            System.out.println("Ma khach hang khong ton tai.");
            return;
        }

        sc.getPhongChieu().hienThiSoDoGhe(); 
        System.out.print("Nhap vi tri Ghe ban muon đat (VD: A1): ");
        String maGhe = scanner.nextLine().toUpperCase();
        
        try {
            int hang = maGhe.charAt(0) - 'A';
            int cot = Integer.parseInt(maGhe.substring(1)) - 1;
            
            Ghe ghe = sc.getPhongChieu().getGhe(hang, cot);
            
            if (ghe == null) {
                System.out.println("Vi tri ghe khong hop le!");
                return;
            }

            Ve veMoi = sc.banVe(kh, ghe);
            if (veMoi != null) {
                System.out.print("Chon phuong thuc thanh toan (Tien mat/The): ");
                String phuongThuc = scanner.nextLine();
                veMoi.thucHienThanhToan(phuongThuc);
                System.out.println("--- ĐAT VE THANH CONG ---");
                System.out.println("Ma Ve: " + veMoi.getMaVe() + ", Ghe: " + ghe.getMaGhe() + ", Tong tien: " + String.format("%,.0f", veMoi.getGiaTien()) + " VND");
            }

        } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
             System.out.println("Loi nhap lieu. Vi tri ghe phai ở đinh dang: Ky tu (Hang) + So (Cot), vi du A1.");
        }
    }
    
    private static void khoiTaoDuLieuMau() {
        // Khách hàng
        qlKhachHang.themKhachHang(new KhachHang("KH01", "Nguyen Van An", "0901", 50, 20)); // 20 tuổi
        qlKhachHang.themKhachHang(new KhachHang("KH02", "Tran Thi Be", "0902", 10, 10)); // 10 tuổi
        
        // Phim
        Phim phimNL = new PhimNguoiLon("P001", "Ke cap mat trang 18+", 120, "Dao dien X");
        Phim phimTE = new PhimTreEm("P002", "Chu cho thong minh", 90, "Dao dien Y");
        qlPhim.themPhim(phimNL);
        qlPhim.themPhim(phimTE);
        
        // Phòng Chiếu
        PhongChieu phong01 = new PhongChieu("R1", 5, 5); // 5 hàng (A-E), 5 cột (1-5)
        qlPhongChieu.themPhongChieu(phong01);
        
        // Suất Chiếu
        qlSuatChieu.themSuatChieu(new SuatChieu("SC01", phimNL, phong01, "2025-12-02 18:00", 120000));
        qlSuatChieu.themSuatChieu(new SuatChieu("SC02", phimTE, phong01, "2025-12-02 10:00", 90000));
        
        System.out.println("da tai xong du lieu mau.");
    }
}