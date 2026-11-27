import java.util.Scanner;

class Penyewa {
    String nama;
    boolean isMember;

    Penyewa (String nama) {
        this.nama = nama;
    }
}
public class renday2 {
    static double hitungDiskon(int durasi) {
    if (durasi >= 5) return 0.20;
    if (durasi >= 3) return 0.10;
    return 0.0;

    }
    static double hitungTotalPajak(double total, double pajak) {
        return total + total * pajak;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan Nama Penyewa = ");
        Penyewa p = new Penyewa(input.nextLine());

        System.out.println("=== JENIS ===");
        System.out.println("1. Rumput Rp.50.000");
        System.out.println("2. Matras Rp.70.000");
        System.out.println("Masukkan Pilihan = ");
        int pilihan = input.nextInt();

        String jenis;
        double harga;

        switch(pilihan) {
            case 1: jenis = "Rumput"; harga = 50000; break;
            case 2: jenis = "Matras"; harga = 70000; break;
            default: jenis = "Rumput"; harga = 50000;

        }

        System.out.println("=== PILIHAN HARI ===");
        System.out.println("1. Senin");
        System.out.println("2. Selasa");
        System.out.println("3. Rabu");
        System.out.println("4. Kamis");
        System.out.println("5. Jumat");
        System.out.println("6. Sabtu");
        System.out.println("7. Minggu");
        System.out.print("Masukkan pilihan hari = ");
        int pilihHari = input.nextInt();

        String hari;
        double tambahan = 0;

    switch(pilihHari) {
        case 1: hari = "Senin"; break;
        case 2: hari = "Selasa"; break;
        case 3: hari = "Rabu"; break;
        case 4: hari = "Kamis"; break;
        case 5: hari = "Jummat"; break;
        case 6: hari = "Sabtu"; tambahan = 10000; break;
        case 7: hari = "Minggu"; tambahan = 10000; break;
        default: hari = "Senin";
    }

    int jamMulai;
    do {
        System.out.println("Masukkan jam yang diinginkan = ");
        jamMulai = input.nextInt();
    } while(jamMulai < 8 || jamMulai > 22);

    double tambahanJam = 0;
    if (jamMulai >= 18) {
        tambahanJam = 100000;
    }

    int durasi;
    do {
        System.out.println("Masukkan durasi = ");
        durasi = input.nextInt();
    }while(durasi <= 0);

    int jamSelesai = jamMulai + durasi;

    p.isMember = durasi >= 5;
    double total = (harga + tambahan + tambahanJam) * durasi;
    total -= total * hitungDiskon(durasi);
    double akhir = hitungTotalPajak(total, 0.10);

    System.out.println("== STRUK ===");
    System.out.println("Nama    = " + p.nama);
    System.out.println("Member  = " + (p.isMember ? "Yes (Gratis Air Minum)" : "No"));
    System.out.println("Jenis   = " + jenis);
    System.out.println("Hari    = " + hari);
    System.out.println("Jam     = " + jamMulai + ":00 - " + jamSelesai + ":00");
    System.out.println("Durasi  = " + durasi + " jam");
    System.out.println("Total   = " + total);
    System.out.println("+Pajak  = " + akhir);
    }
}
