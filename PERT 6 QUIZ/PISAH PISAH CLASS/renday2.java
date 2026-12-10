import java.util.Scanner;

public class renday2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nama penyewa = ");
        String nama = input.nextLine();
    
        System.out.print("Jenis (1. Rumput 50000, 2. Matras 70000) = ");
        int pilihan = input.nextInt();   

    Lapangan lapangan;
    switch (pilihan) {
        case 1: lapangan = new Lapangan("Rumput", 50000); break;
        case 2: lapangan = new Lapangan("Matras", 70000); break;
        default: lapangan = new Lapangan("Rumput", 50000);
    }      

    System.out.print("Hari (1=Senin ... 7=Minggu) = ");
    String hari;
    switch (input.nextInt()) {
        case 1: hari = "Senin"; break;
        case 2: hari = "Selasa"; break;
        case 3: hari = "Rabu"; break;
        case 4: hari = "Kamis"; break;
        case 5: hari = "Jumat"; break;
        case 6: hari = "Sabtu"; break;
        case 7: hari = "Minggu"; break;
        default: hari = "Senin";
    }   

        System.out.print("Jam mulai (8-22) = ");
        int jam = input.nextInt();

        System.out.print("Durasi (jam) = ");
        int durasi = input.nextInt();

        Penyewa p = new Penyewa(nama, durasi);
        Jadwal j = new Jadwal(hari, jam);

        double hargaPerJam = lapangan.getHarga() + j.getTambahanHari() + j.getTambahanJam();
        double total = hargaPerJam * durasi;

        double diskon = 0;
        if (durasi >= 5) diskon = 0.20;
        else if (durasi >= 3) diskon = 0.10;
        total = total - total * diskon;

        double akhir = total + total * 0.10;

        System.out.println("\n=== STRUK ===");
        System.out.println("Nama   = " + p.getNama());
        System.out.println("Member = " + (p.isMember() ? "Yes (Gratis Air Minum)" : "No"));
        System.out.println("Jenis  = " + lapangan.getJenis());
        System.out.println("Hari   = " + j.getHari());
        System.out.println("Jam    = " + jam + ":00 - " + j.getJamSelesai(durasi) + ":00");
        System.out.println("Durasi = " + durasi + " jam");
        System.out.println("Total  = " + total);
        System.out.println("+Pajak = " + akhir);
    }
}