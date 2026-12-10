# 📚 Pertemuan 7 — Urutan Pemanggilan Method dan Pass-by-Value/Reference

Tiga program kecil untuk melihat apa yang sebenarnya terjadi saat method dipanggil dan saat data dikirim sebagai argumen.

## 🎯 Tujuan Pembelajaran

- Memahami urutan eksekusi method (call stack).
- Membedakan pass-by-value untuk tipe primitif.
- Memahami reference pada array/object.
- Menjelaskan kenapa perubahan di dalam method kadang terlihat, kadang tidak.

## 📖 Ringkasan Materi

`Callingsequence.java` mencetak urutan `main → hitung → kaliDua`. `Simplevariables.java` mengirim `int` ke method dan menunjukkan nilai asli tidak berubah. `Referencevariables.java` mengirim array dan menunjukkan isi array berubah karena referensinya sama.

## 🧩 Komponen Utama yang Diterapkan

### 🔁 Urutan Pemanggilan

```java
int hasil = hitung(5);          // 2
// ...
static int hitung(int x) {
    int y = kaliDua(x);         // 3
    return y;                   // 4
}
```

Output bernomor `1` sampai `5` memperlihatkan alur masuk dan keluarnya method.

### 🔢 Pass-by-Value (Primitif)

```java
int angka = 10;
tambahLima(angka);
System.out.println(angka); // tetap 10

static void tambahLima(int x) {
    x = x + 5;
}
```

`x` adalah salinan; mengubahnya tidak mengubah `angka`.

### 🧷 Reference (Array)

```java
int[] data = {1, 2, 3};
ubahData(data);
System.out.println(data[0]); // 99

static void ubahData(int[] arr) {
    arr[0] = 99;
}
```

`arr` menunjuk ke array yang sama, jadi perubahan isinya terlihat di luar method.

## 🔑 Konsep Kunci & Catatan

- Java selalu **pass-by-value**; untuk object, yang disalin adalah *reference*-nya.
- Primitif (`int`, `double`, `boolean`) disalin nilainya.
- Array dan object berbagi referensi yang sama.
- Call stack bekerja LIFO: method terakhir dipanggil, pertama selesai.
- Urutan `println` membantu melacak alur eksekusi.

## 📂 File di Pertemuan Ini

| File | Isi |
| :--- | :--- |
| `Callingsequence.java` | Menampilkan urutan pemanggilan `main → hitung → kaliDua`. |
| `Simplevariables.java` | Membuktikan `int` dikirim sebagai salinan. |
| `Referencevariables.java` | Membuktikan array dikirim sebagai referensi. |

## ▶️ Cara Menjalankan

```bash
cd "PERT 7 QUIZ"
javac Callingsequence.java Simplevariables.java Referencevariables.java
java Callingsequence
java Simplevariables
java Referencevariables
```

## ✅ Kesimpulan

Method tidak selalu mengubah data asli. Untuk tipe primitif, method bekerja pada salinan; untuk array/object, method bekerja pada referensi yang sama. Memahami ini mencegah bug yang membingungkan.
