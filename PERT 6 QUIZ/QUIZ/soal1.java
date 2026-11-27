class Buku {
    String judul;
    String penulis;
    int tahunTerbit;

    Buku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    void tampilkanInfo() {
        System.out.println("Daftar Buku Perpustakaan Rendy");
        System.out.println("Judul       = " +judul);
        System.out.println("Penulis     = " +penulis);
        System.out.println("TahunTerbit = " +tahunTerbit);
    }
}

public class soal1 {
    public static void main(String[] args) {
        
        Buku satu = new Buku("SOAL BOCORAN UTBK 2026", "Hakim", 2026);
        Buku dua = new Buku("SOAL BOCORAN TKA 2026", "Damar", 2026);

        satu.tampilkanInfo();
        System.out.println();
        dua.tampilkanInfo();
    }
}