package pertemuan10;

public class Main {
    public static void main(String[] args) {
        Hewan kucing = new Kucing("Miko");
        Hewan anjing = new Anjing("Bruno");
        Hewan burung = new Burung("Kiki");

        System.out.println("Nama kucing sebelum diubah: " + kucing.getNama());
        kucing.setNama("Mimi");
        System.out.println("Nama kucing setelah diubah: " + kucing.getNama());

        Hewan[] daftarHewan = {kucing, anjing, burung};

        for (Hewan hewan : daftarHewan) {
            System.out.println("\n=== " + hewan.getNama() + " ===");
            hewan.bergerak();
            hewan.bersuara();
            hewan.berkembangBiak();
        }
    }
}
