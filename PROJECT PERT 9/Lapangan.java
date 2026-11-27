public class Lapangan {
    protected String jenis;
    protected double hargaPerJam;

    public Lapangan(String jenis, double hargaPerJam) {
        this.jenis = jenis;
        this.hargaPerJam = hargaPerJam;
    }

    public String getJenis() {
        return jenis;
    }

    public double getHargaPerJam() {
        return hargaPerJam;
    }

    public String getInfo() {
        return jenis + " - Rp." + (int) hargaPerJam;
    }
}