import java.util.Scanner;

public class Main {

    static final String[] HARI = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu", "Minggu"};

    static int bacaAngka(Scanner input, String teks, int min, int max) {
        int n;
        do {
            System.out.print(teks);
            n = input.nextInt();
            if (n < min || n > max) {
                System.out.println("Input harus antara " + min + " sampai " + max + "!");
            }
        } while (n < min || n > max);
        return n;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Nama Penyewa = ");
        String nama = input.nextLine();

        int jumlahMain = bacaAngka(input, "Sudah berapa kali main di sini? = ", 0, 1000);

        // Jika sudah pernah main minimal 5 kali, otomatis dibuat sebagai objek PenyewaMember
        Penyewa p;
        if (jumlahMain >= 5) {
            p = new PenyewaMember(nama, jumlahMain);
        } else {
            p = new Penyewa(nama, jumlahMain);
        }

        Lapangan[] daftar = {new LapanganRumput(), new LapanganMatras()};
        System.out.println("\n=== JENIS LAPANGAN ===");
        for (int i = 0; i < daftar.length; i++) {
            System.out.println((i + 1) + ". " + daftar[i].getInfo());
        }
        Lapangan lapangan = daftar[bacaAngka(input, "Masukkan Pilihan = ", 1, daftar.length) - 1];

        System.out.println("\n=== PILIHAN HARI ===");
        for (int i = 0; i < HARI.length; i++) {
            System.out.println((i + 1) + ". " + HARI[i]);
        }
        String hari = HARI[bacaAngka(input, "Masukkan pilihan hari = ", 1, HARI.length) - 1];

        int jamMulai = bacaAngka(input, "\nMasukkan jam mulai (8-22) = ", 8, 22);
        int maksDurasi = 24 - jamMulai;
        int durasi = bacaAngka(input, "Masukkan durasi (1-" + maksDurasi + " jam) = ", 1, maksDurasi);

        new Pemesanan(p, lapangan, hari, jamMulai, durasi).cetakStruk();
        input.close();
    }
}