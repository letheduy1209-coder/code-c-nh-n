public class Ghe {
    private String maGhe;
    private boolean daDat;

    public Ghe(String maGhe) {
        this.maGhe = maGhe;
        this.daDat = false;
    }

    @Override
    public String toString() {
        return maGhe + (daDat ? " (da dat)" : " (Trong)");
    }

    // Getters
    public String getMaGhe() { return maGhe; }
    public boolean isDaDat() { return daDat; }

    // Setters
    public void setMaGhe(String maGhe) { this.maGhe = maGhe; }
    public void setDaDat(boolean daDat) { this.daDat = daDat; }
}