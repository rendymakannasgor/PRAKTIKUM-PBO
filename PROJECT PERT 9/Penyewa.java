// Single Inheritance: Person -> Penyewa
// Sekaligus menjadi superclass untuk PenyewaMember (Multilevel)
public class Penyewa extends Person {
    protected int jumlahMain;

    public Penyewa(String nama, int jumlahMain) {
        super(nama);
        this.jumlahMain = jumlahMain;
    }

    public int getJumlahMain() {
        return jumlahMain;
    }

    public String getStatusMember() {
        return "No (Riwayat main: " + jumlahMain + "x)";
    }

    // Penyewa reguler belum dapat diskon member
    public double getDiskonMember() {
        return 0.0;
    }
}