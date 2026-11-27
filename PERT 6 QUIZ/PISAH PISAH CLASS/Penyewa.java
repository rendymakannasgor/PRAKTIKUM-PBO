public class Penyewa {
    private String nama;
    private int durasi;

    public Penyewa(String nama, int durasi) {
        this.nama = nama;
        this.durasi = durasi;
    }

    public String getNama() { return nama; }
    public int getDurasi() { return durasi; }
    public boolean isMember() { return durasi >= 5; }
}