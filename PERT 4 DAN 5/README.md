# 📚 Pertemuan 4 & 5 — Method, Switch, Perulangan, dan Class Dasar

Dua pertemuan digabung dalam satu program: perhitungan sewa lapangan futsal yang dipecah menjadi beberapa method dan mulai memakai class sederhana.

## 🎯 Tujuan Pembelajaran

- Memecah program menjadi method yang punya satu tugas.
- Mengirim parameter dan mengembalikan nilai dari method.
- Memakai `switch` untuk memilih opsi.
- Memakai `do-while` untuk memvalidasi input.
- Membuat class sederhana dengan field dan constructor.

## 📖 Ringkasan Materi

Program `renday2.java` menghitung biaya sewa lapangan. Pengguna memasukkan nama, jenis lapangan, hari, jam mulai, dan durasi. Program menambahkan biaya akhir pekan dan jam malam, memberi diskon berdasarkan durasi, menambahkan pajak 10%, lalu mencetak struk.

## 🧩 Komponen Utama yang Diterapkan

### 🧱 Class Sederhana

```java
class Penyewa {
    String nama;
    boolean isMember;

    Penyewa(String nama) {
        this.nama = nama;
    }
}
```

### 🧮 Method dengan Parameter dan Return

```java
static double hitungDiskon(int durasi) {
    if (durasi >= 5) return 0.20;
    if (durasi >= 3) return 0.10;
    return 0.0;
}
```

### 🔀 Switch untuk Pilihan

```java
switch (pilihan) {
    case 1: jenis = "Rumput"; harga = 50000; break;
    case 2: jenis = "Matras"; harga = 70000; break;
    default: jenis = "Rumput"; harga = 50000;
}
```

### 🔁 Do-While untuk Validasi

```java
do {
    System.out.println("Masukkan jam yang diinginkan = ");
    jamMulai = input.nextInt();
} while (jamMulai < 8 || jamMulai > 22);
```

Perulangan berjalan minimal sekali sampai input valid.

### 🧾 Perhitungan dan Struk

```java
double total = (harga + tambahan + tambahanJam) * durasi;
total -= total * hitungDiskon(durasi);
double akhir = hitungTotalPajak(total, 0.10);
```

## 🔑 Konsep Kunci & Catatan

- `static` membuat method bisa dipanggil tanpa object.
- `return` menghentikan method dan mengirim nilai.
- `do-while` cocok untuk input yang harus divalidasi.
- `switch` butuh `break` agar tidak jatuh ke `case` berikutnya.
- `this.nama` membedakan field dari parameter.
- Logika bisnis: diskon 20% untuk ≥5 jam, 10% untuk ≥3 jam, pajak 10%.

## 📂 File di Pertemuan Ini

| File | Isi |
| :--- | :--- |
| `renday2.java` | Program sewa futsal: class `Penyewa`, method diskon/pajak, `switch`, `do-while`. |

## ▶️ Cara Menjalankan

```bash
cd "PERT 4 DAN 5"
javac renday2.java
java renday2
```

## ✅ Kesimpulan

Pertemuan ini menunjukkan cara merapikan program besar: logika dipecah ke method, pilihan ditangani `switch`, input divalidasi `do-while`, dan data mulai dibungkus class.
