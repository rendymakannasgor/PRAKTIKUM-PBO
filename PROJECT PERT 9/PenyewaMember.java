// Multilevel Inheritance: Person -> Penyewa -> PenyewaMember
public class PenyewaMember extends Penyewa {
    public PenyewaMember(String nama, int jumlahMain) {
        super(nama, jumlahMain);
    }

    @Override
    public String getStatusMember() {
        return "Yes (Riwayat main: " + jumlahMain + "x - Gratis Air Minum)";
    }

    // Override: Member mendapat diskon tambahan 10%
    @Override
    public double getDiskonMember() {
        return 0.10;
    }
}