# 📚 Pertemuan 6 — Class, Object, Encapsulation, dan Constructor

Pertemuan ini fokus pada cara membungkus data dan perilaku ke dalam class, lalu memisahkan tanggung jawab antar class. Ada dua bagian: refactor program futsal dan quiz class.

## 🎯 Tujuan Pembelajaran

- Membuat class dengan field `private`.
- Menulis constructor untuk mengisi field saat object dibuat.
- Mengakses data lewat getter dan setter.
- Memisahkan class berdasarkan tanggung jawab.
- Menambahkan validasi di setter.

## 📖 Ringkasan Materi

Folder **PISAH PISAH CLASS** memecah program futsal menjadi `Lapangan`, `Jadwal`, `Penyewa`, dan `renday2` sebagai main. Folder **QUIZ** berisi latihan class `Mahasiswa` (encapsulation + validasi nilai) dan `Buku` (class + constructor + method).

## 🧩 Komponen Utama yang Diterapkan

### 🔒 Field Private dan Getter

```java
public class Lapangan {
    private String jenis;
    private double harga;

    public Lapangan(String jenis, double harga) {
        this.jenis = jenis;
        this.harga = harga;
    }

    public String getJenis() { return jenis; }
    public double getHarga() { return harga; }
}
```

### 🧱 Constructor

```java
Penyewa p = new Penyewa(nama, durasi);
Jadwal j = new Jadwal(hari, jam);
```

Constructor dijalankan otomatis saat `new`.

### 🛡️ Setter dengan Validasi

```java
public void setNilaiTugas(double nilai) {
    if (nilai >= 0 && nilai <= 100) {
        this.nilaiTugas = nilai;
    } else {
        System.out.println("Nilai Tugas tidak valid, harus 0 - 100");
    }
}
```

### 🧩 Memisahkan Class

```java
Lapangan lapangan;
switch (pilihan) {
    case 1: lapangan = new Lapangan("Rumput", 50000); break;
    case 2: lapangan = new Lapangan("Matras", 70000); break;
    default: lapangan = new Lapangan("Rumput", 50000);
}
```

## 🔑 Konsep Kunci & Catatan

- **Encapsulation**: field `private`, akses lewat getter/setter.
- Constructor biasanya bernama sama dengan class dan tidak punya return type.
- `this` merujuk ke object saat ini.
- Getter membaca nilai; setter mengubah nilai dan bisa memvalidasi.
- `PERT 6 QUIZ/QUIZ/Mahasiswa.java` adalah **quiz yang belum selesai** karena kehabisan waktu, dan diunggah apa adanya sesuai arahan asisten: `setNilaiUAS` belum menyimpan nilai dan `main` memanggil `tampilkanData()` yang belum didefinisikan.
- `soal1.java` (class `Buku`) sudah lengkap dan bisa dijalankan.

## 📂 File di Pertemuan Ini

| Folder | File | Isi |
| :--- | :--- | :--- |
| `PISAH PISAH CLASS` | `Lapangan.java` | Menyimpan jenis dan harga lapangan. |
| `PISAH PISAH CLASS` | `Jadwal.java` | Mengelola hari, jam mulai, dan tambahan biaya. |
| `PISAH PISAH CLASS` | `Penyewa.java` | Menyimpan nama, durasi, dan status member. |
| `PISAH PISAH CLASS` | `renday2.java` | Main program sewa futsal. |
| `QUIZ` | `Mahasiswa.java` | Quiz class mahasiswa dengan getter/setter dan validasi (belum selesai). |
| `QUIZ` | `main.java` | Main untuk `Mahasiswa` (ikut belum selesai). |
| `QUIZ` | `soal1.java` | Class `Buku` dan main untuk menampilkan data buku. |

## ▶️ Cara Menjalankan

Program futsal:

```bash
cd "PERT 6 QUIZ/PISAH PISAH CLASS"
javac *.java
java renday2
```

Quiz buku:

```bash
cd "PERT 6 QUIZ/QUIZ"
javac soal1.java
java soal1
```

`Mahasiswa.java` + `main.java` adalah quiz yang belum selesai (kehabisan waktu saat praktikum) dan diunggah apa adanya, jadi belum bisa dijalankan. `soal1.java` tetap bisa dijalankan.

## ✅ Kesimpulan

Pertemuan ini mengubah cara menulis program: data tidak lagi tersebar di `main`, tetapi dibungkus class dengan batas akses yang jelas. Encapsulation membuat kode lebih aman dan mudah diubah.
