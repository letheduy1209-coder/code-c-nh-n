public class PhongChieu {
    private String maPhong;
    private int soHang;
    private int soCot;
    private Ghe[][] danhSachGhe;

    public PhongChieu(String maPhong, int soHang, int soCot) {
        this.maPhong = maPhong;
        this.soHang = soHang;
        this.soCot = soCot;
        khoiTaoGhe();
    }

    private void khoiTaoGhe() {
        danhSachGhe = new Ghe[soHang][soCot];
        for (int i = 0; i < soHang; i++) {
            for (int j = 0; j < soCot; j++) {
                String maGhe = (char)('A' + i) + String.valueOf(j + 1);
                danhSachGhe[i][j] = new Ghe(maGhe);
            }
        }
    }
    
    public Ghe getGhe(int hang, int cot) {
        if (hang >= 0 && hang < soHang && cot >= 0 && cot < soCot) {
            return danhSachGhe[hang][cot];
        }
        return null;
    }

    public void hienThiSoDoGhe() {
        System.out.println("--- SO DO GHE PHONG " + maPhong + " ---");
        for (int i = 0; i < soHang; i++) {
            System.out.print((char)('A' + i) + " | ");
            for (int j = 0; j < soCot; j++) {
                System.out.print(danhSachGhe[i][j].isDaDat() ? "X " : (j + 1) + " ");
            }
            System.out.println();
        }
    }

    // Getters
    public String getMaPhong() { return maPhong; }
    public int getSoHang() { return soHang; }
    public int getSoCot() { return soCot; }
    public Ghe[][] getDanhSachGhe() { return danhSachGhe; }

    // Setters
    public void setMaPhong(String maPhong) { this.maPhong = maPhong; }
    public void setSoHang(int soHang) { this.soHang = soHang; }
    public void setSoCot(int soCot) { this.soCot = soCot; }
    public void setDanhSachGhe(Ghe[][] danhSachGhe) { this.danhSachGhe = danhSachGhe; }
}