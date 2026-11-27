public class Jadwal {
    private String hari;
    private int jamMulai;

    public Jadwal(String hari, int jamMulai) {
        this.hari = hari;
        this.jamMulai = jamMulai;
    }

    public String getHari() { return hari; }
    public int getJamMulai() { return jamMulai; }

    public double getTambahanHari() {
        return (hari.equals("Sabtu") || hari.equals("Minggu")) ? 10000 : 0;
    }

    public double getTambahanJam() {
        return jamMulai >= 18 ? 10000 : 0;
    }

    public int getJamSelesai(int durasi) { return jamMulai + durasi; }
}