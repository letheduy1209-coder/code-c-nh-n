public class PhimNguoiLon extends Phim {
    private static final int TUOI_TOI_THIEU = 18;

    public PhimNguoiLon(String maPhim, String tenPhim, int thoiLuong, String daoDien) {
        super(maPhim, tenPhim, thoiLuong, daoDien);
    }

    @Override
    public boolean kiemTraDieuKienXem(KhachHang khachHang) {
        return khachHang.getTuoi() >= TUOI_TOI_THIEU;
    }
}