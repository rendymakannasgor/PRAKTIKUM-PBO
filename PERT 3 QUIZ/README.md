# 📚 Pertemuan 3 — Percabangan dan Logika Kondisi

Empat soal quiz untuk melatih `if`, `else`, `else if`, operator perbandingan, dan modulus.

## 🎯 Tujuan Pembelajaran

- Menulis percabangan dengan `if` dan `else`.
- Memakai `else if` untuk banyak kemungkinan.
- Memakai operator relasional (`>`, `==`) dan modulus (`%`).
- Menangani input yang tidak valid dengan cabang `else`.

## 📖 Ringkasan Materi

Quiz berisi empat kasus: mencari bilangan terbesar, menentukan genap/ganjil, menghitung diskon belanja, dan mengubah kode angka menjadi nama hari.

## 🧩 Komponen Utama yang Diterapkan

### 🔢 Membandingkan Dua Bilangan

```java
if (bil1 > bil2) {
    System.out.println("Bilangan terbesar adalah: " + bil1);
} else {
    System.out.println("Bilangan terbesar adalah: " + bil2);
}
```

### ⚖️ Genap atau Ganjil

```java
if (angka % 2 == 0) {
    System.out.println(angka + " adalah bilangan genap.");
} else {
    System.out.println(angka + " adalah bilangan ganjil.");
}
```

`%` menghasilkan sisa bagi; sisa `0` berarti genap.

### 💸 Diskon Belanja

```java
if (totalBelanja > 100000) {
    double diskon = totalBelanja * 0.10;
    double totalBayar = totalBelanja - diskon;
    // ...
}
```

### 📅 Konversi Kode Hari

```java
if (kode == 1) {
    System.out.println("Senin");
} else if (kode == 2) {
    // ...
} else {
    System.out.println("Kode yang Anda masukkan salah!");
}
```

## 🔑 Konsep Kunci & Catatan

- `=` untuk memberi nilai, `==` untuk membandingkan.
- Rantai `else if` berhenti di cabang pertama yang bernilai `true`.
- Selalu sediakan `else` untuk input di luar rentang.
- `0.10` sama dengan 10%; tulis sebagai desimal.
- Kode hari memakai rentang `0–6` sesuai soal.

## 📂 File di Pertemuan Ini

| File | Isi |
| :--- | :--- |
| `soal1.java` | Mencari bilangan terbesar dari dua input. |
| `soal2.java` | Menentukan bilangan genap atau ganjil. |
| `soal3.java` | Menghitung diskon 10% untuk belanja di atas Rp100.000. |
| `soal4.java` | Mengubah kode `0–6` menjadi nama hari. |

## ▶️ Cara Menjalankan

```bash
cd "PERT 3 QUIZ"
javac soal1.java soal2.java soal3.java soal4.java
java soal1
java soal2
java soal3
java soal4
```

## ✅ Kesimpulan

Percabangan membuat program bisa mengambil keputusan. Dengan `if/else`, `else if`, dan operator logika, program menangani banyak kondisi dan input yang salah.
