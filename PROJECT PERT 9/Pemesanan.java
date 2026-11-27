public class Pemesanan {
    private static final double PAJAK = 0.10;
    private static final double TAMBAHAN_AKHIR_PEKAN = 10000;
    private static final double TAMBAHAN_MALAM = 100000;
    private static final int JAM_MALAM = 18;

    private final Penyewa penyewa;
    private final Lapangan lapangan;
    private final String hari;
    private final int jamMulai;
    private final int durasi;

    public Pemesanan(Penyewa penyewa, Lapangan lapangan, String hari, int jamMulai, int durasi) {
        this.penyewa = penyewa;
        this.lapangan = lapangan;
        this.hari = hari;
        this.jamMulai = jamMulai;
        this.durasi = durasi;
    }

    private double hitungDiskonDurasi() {
        if (durasi >= 5) return 0.15;
        if (durasi >= 3) return 0.05;
        return 0.0;
    }

    public double hitungTotal() {
        double perJam = lapangan.getHargaPerJam();
        if (hari.equals("Sabtu") || hari.equals("Minggu")) perJam += TAMBAHAN_AKHIR_PEKAN;
        if (jamMulai >= JAM_MALAM) perJam += TAMBAHAN_MALAM;

        double subtotal = perJam * durasi;
        double totalPersenDiskon = hitungDiskonDurasi() + penyewa.getDiskonMember();
        return subtotal - (subtotal * totalPersenDiskon);
    }

    public double hitungTotalPajak() {
        double total = hitungTotal();
        return total + (total * PAJAK);
    }

    public void cetakStruk() {
        int totalDiskonPersen = (int) ((hitungDiskonDurasi() + penyewa.getDiskonMember()) * 100);

        System.out.println("\n========== STRUK PEMESANAN ==========");
        System.out.println("Nama    = " + penyewa.getNama());
        System.out.println("Member  = " + penyewa.getStatusMember());
        System.out.println("Jenis   = " + lapangan.getJenis());
        System.out.println("Hari    = " + hari);
        System.out.println("Jam     = " + jamMulai + ":00 - " + (jamMulai + durasi) + ":00");
        System.out.println("Durasi  = " + durasi + " jam");
        System.out.println("Diskon  = " + totalDiskonPersen + "%");
        System.out.println("Total   = Rp." + (int) hitungTotal());
        System.out.println("+Pajak  = Rp." + (int) hitungTotalPajak());
        System.out.println("=====================================");
    }
}