public class Mahasiswa {
    private String nim;
    private String nama;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;

public Mahasiswa(String nim, String nama, double nilaiTugas, double nilaiUTS, double nilaiUAS) {
    this.nim = nim;
    this.nama = nama;
    setNilaiTugas(nilaiTugas);
    setNilaiUTS(nilaiUTS);
    setNilaiUAS(nilaiUAS);

    }
    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }
    public double getNilaiTugas() {
        return nilaiTugas;
    }
    public double getNilaiUTS() {
        return nilaiUTS;
    }
    public double getNilaiUAS() {
        return nilaiUAS;
    }

    public void setNilaiTugas(double nilai) {
        if(nilai >= 0 && nilai <=100) {
            this.nilaiTugas = nilai;
        } else {
            System.out.println("Nilai Tugas tidak valid, harus 0 - 100");
        }
    }

    public void setNilaiUTS(double nilai) {
        if(nilai >= 0 && nilai <=100) {
            this.nilaiUTS = nilai;
        } else {
            System.out.println("Nilai UTS tidak valid, harus 0 - 100");
        }
    }

    public void setNilaiUAS(double nilai) {
        if(nilai >= 0 && nilai <= 100) ;