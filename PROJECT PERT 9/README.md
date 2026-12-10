# 📚 Project Pertemuan 9 — Sistem Penyewaan Lapangan Futsal

Mini project yang menggabungkan semua materi OOP: inheritance, polymorphism, encapsulation, composition, array of objects, dan validasi input.

## 🎯 Tujuan Pembelajaran

- Merancang program dari beberapa class yang saling bekerja sama.
- Menerapkan inheritance dan polymorphism pada kasus nyata.
- Menjaga data tetap `private`/`protected` dan diakses lewat method.
- Menggunakan array untuk menyimpan daftar object.
- Menulis aturan bisnis dan validasi input yang jelas.

## 📖 Ringkasan Materi

`Main.java` meminta nama penyewa dan riwayat bermain. Jika sudah bermain ≥5 kali, penyewa dibuat sebagai `PenyewaMember`. Pengguna memilih lapangan, hari, jam, dan durasi; `Pemesanan` menghitung biaya, diskon, dan pajak, lalu mencetak struk.

## 🧩 Komponen Utama yang Diterapkan

### 👤 Hierarki Penyewa

```java
public class Person { /* ... */ }

public class Penyewa extends Person { /* ... */ }

public class PenyewaMember extends Penyewa {
    @Override
    public double getDiskonMember() { return 0.10; }
}
```

Single inheritance `Person → Penyewa`, lalu multilevel `Person → Penyewa → PenyewaMember`.

### 🏟️ Hierarki Lapangan

```java
public class Lapangan { /* ... */ }

public class LapanganRumput extends Lapangan {
    public LapanganRumput() { super("Rumput", 50000); }
}

public class LapanganMatras extends Lapangan {
    public LapanganMatras() { super("Matras", 70000); }
}
```

Hierarchical inheritance: satu induk, dua class anak.

### 🧾 Composition

```java
public class Pemesanan {
    private final Penyewa penyewa;
    private final Lapangan lapangan;
    private final String hari;
    private final int jamMulai;
    private final int durasi;
}
```

`Pemesanan` memiliki (`has-a`) `Penyewa` dan `Lapangan`, bukan mewarisinya.

### 🧮 Array of Objects dan Polymorphism

```java
Lapangan[] daftar = {new LapanganRumput(), new LapanganMatras()};
// ...
Penyewa p;
if (jumlahMain >= 5) {
    p = new PenyewaMember(nama, jumlahMain);
} else {
    p = new Penyewa(nama, jumlahMain);
}
```

### ✅ Validasi Input

```java
static int bacaAngka(Scanner input, String teks, int min, int max) {
    do {
        System.out.print(teks);
        n = input.nextInt();
        if (n < min || n > max) {
            System.out.println("Input harus antara " + min + " sampai " + max + "!");
        }
    } while (n < min || n > max);
    return n;
}
```

## 🔑 Konsep Kunci & Catatan

- `protected` dipakai agar field bisa diakses subclass tanpa membuka ke publik.
- `final` membuat konstanta tidak bisa diubah setelah constructor.
- Diskon durasi: 15% untuk ≥5 jam, 5% untuk ≥3 jam.
- Member mendapat tambahan diskon 10%.
- Akhir pekan +Rp10.000/jam; mulai jam 18.00 +Rp100.000/jam.
- Pajak 10% dihitung setelah diskon.
- Array `Lapangan[]` menyimpan dua object berbeda dan memanggil method yang sama (polymorphism).

## 📂 File di Pertemuan Ini

| File | Isi |
| :--- | :--- |
| `Person.java` | Superclass dengan field `nama`. |
| `Penyewa.java` | Anak `Person`, menyimpan riwayat main dan diskon reguler. |
| `PenyewaMember.java` | Anak `Penyewa`, menambah diskon 10% dan status member. |
| `Lapangan.java` | Superclass lapangan dengan jenis dan harga per jam. |
| `LapanganRumput.java` | Lapangan rumput Rp50.000/jam. |
| `LapanganMatras.java` | Lapangan matras Rp70.000/jam. |
| `Pemesanan.java` | Menghitung total, diskon, pajak, dan mencetak struk. |
| `Main.java` | Input pengguna, pemilihan lapangan, dan validasi. |

## ▶️ Cara Menjalankan

```bash
cd "PROJECT PERT 9"
javac Main.java
java Main
```

Cukup kompilasi `Main.java`; `javac` otomatis ikut mengompilasi class lain yang dipakai. Jangan pakai `javac *.java` di folder ini karena `tempCodeRunnerFile.java` juga mendeklarasikan `public class Main`, sehingga kompilasi bentrok.

## ✅ Kesimpulan

Project ini adalah ringkasan seluruh materi PBO: class dan object, encapsulation, inheritance, polymorphism, composition, array, serta validasi. Struktur yang rapi membuat aturan bisnis mudah diubah tanpa merusak bagian lain.
