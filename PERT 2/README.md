# 📚 Pertemuan 2 — Output, Operator, Array, dan Perulangan

Pertemuan ini berisi tiga latihan: tes dasar Java, luas persegi panjang, dan luas segitiga. Fokusnya output, operasi matematika, array, dan perulangan.

## 🎯 Tujuan Pembelajaran

- Menampilkan output dan membaca versi Java yang dipakai.
- Melakukan operasi matematika dasar dengan operator perkalian (`*`).
- Menyimpan banyak data di array `String[]`.
- Menelusuri array dengan perulangan `for`.
- Menghitung luas bangun dengan input dari pengguna.

## 📖 Ringkasan Materi

`TesJava.java` adalah program diagnostik: mencetak sapaan, versi Java, hasil perkalian, lalu daftar materi dengan array dan `for`. `LuasPersegiPanjang.java` dan `LuasSegitiga.java` membaca input, menghitung luas, dan mencetak hasil.

## 🧩 Komponen Utama yang Diterapkan

### 🖨️ Output dan Versi Java

```java
System.out.println("Versi Java: " + System.getProperty("java.version"));
```

`System.getProperty` membaca informasi runtime.

### ✖️ Operasi Matematika

```java
int hasil = angka1 * angka2;
double luas = 0.5 * alas * tinggi;
```

Operasi `int` menghasilkan `int`; rumus segitiga memakai `double` agar hasil desimal tidak hilang.

### 🗃️ Array dan Perulangan

```java
String[] daftarMateri = {"Variabel", "Tipe Data", "Perulangan", "Fungsi"};
for (int i = 0; i < daftarMateri.length; i++) {
    System.out.println((i + 1) + ". " + daftarMateri[i]);
}
```

Array menyimpan banyak nilai bertipe sama; `for` menelusurinya dari indeks `0` sampai `length - 1`.

### 📥 Input Angka

```java
double panjang = input.nextDouble();
```

`nextDouble()` membaca angka desimal dari keyboard.

## 🔑 Konsep Kunci & Catatan

- Indeks array dimulai dari `0`, bukan `1`.
- `array.length` adalah properti, bukan method (`length()`).
- Gunakan `double` untuk hasil pembagian atau desimal.
- `println` menambah baris baru; `print` tidak.
- `tempCodeRunnerFile.java` hanya sisa Code Runner, bukan tugas.

## 📂 File di Pertemuan Ini

| File | Isi |
| :--- | :--- |
| `TesJava.java` | Tes output, versi Java, perkalian, array, dan perulangan. |
| `LuasPersegiPanjang.java` | Menghitung luas persegi panjang dari input. |
| `LuasSegitiga.java` | Menghitung luas segitiga dari input. |

## ▶️ Cara Menjalankan

```bash
cd "PERT 2"
javac TesJava.java LuasPersegiPanjang.java LuasSegitiga.java
java TesJava
java LuasPersegiPanjang
java LuasSegitiga
```

## ✅ Kesimpulan

Pertemuan ini melatih output, operator, array, dan perulangan — bekal untuk mengolah banyak data sebelum masuk ke percabangan dan OOP.
