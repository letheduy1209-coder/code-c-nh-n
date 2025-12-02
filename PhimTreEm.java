public class PhimTreEm extends Phim {
    private static final int TUOI_TOI_DA = 12;

    public PhimTreEm(String maPhim, String tenPhim, int thoiLuong, String daoDien) {
        super(maPhim, tenPhim, thoiLuong, daoDien);
    }

    @Override
    public boolean kiemTraDieuKienXem(KhachHang khachHang) {
        return khachHang.getTuoi() <= TUOI_TOI_DA;
    }
}