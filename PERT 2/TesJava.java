public class TesJava {
    public static void main(String[] args) {
        // 1. Tes Output Dasar
        System.out.println("✅ Program TesJava berhasil dijalankan!");
        System.out.println("Versi Java yang digunakan: " + System.getProperty("java.version"));
        System.out.println("-----------------------------------------");

        // 2. Tes Operasi Matematika
        int angka1 = 50;
        int angka2 = 25;
        int hasil = angka1 * angka2;
        System.out.println("Tes Perkalian: " + angka1 + " x " + angka2 + " = " + hasil);

        // 3. Tes Perulangan (Looping) dan Array
        String[] daftarMateri = {"Variabel", "Tipe Data", "Perulangan", "Fungsi"};
        System.out.println("\nTes Array & Perulangan:");
        for (int i = 0; i < daftarMateri.length; i++) {
            System.out.println((i + 1) + ". " + daftarMateri[i]);
        }
        
        System.out.println("-----------------------------------------");
        System.out.println("Pengetesan selesai.");
    }
}