public class Lapangan {
    private String jenis;
    private double harga;

    public Lapangan(String jenis, double harga) {
        this.jenis = jenis;
        this.harga = harga;
    }

    public String getJenis() { return jenis; }
    public double getHarga() { return harga; }
}