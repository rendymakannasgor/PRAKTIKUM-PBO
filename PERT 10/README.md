# 📚 Pertemuan 10 — Inheritance dan Polymorphism pada Hewan

Quiz pertemuan ini membangun satu class induk `Hewan` dengan tiga class anak (`Kucing`, `Anjing`, `Burung`). Setiap anak meng-override perilaku induknya, lalu semua object diproses lewat satu array bertipe `Hewan`.

## 🎯 Tujuan Pembelajaran

- Membuat class anak dengan `extends`.
- Memanggil constructor induk lewat `super(...)`.
- Meng-override method induk memakai `@Override`.
- Menggunakan access modifier `protected`.
- Menjaga field tetap `private` dan mengaksesnya lewat getter/setter.
- Menyimpan object berbeda dalam satu array `Hewan` dan memanggil method yang sama (polymorphism).

## 📖 Ringkasan Materi

`Hewan` menyimpan `nama` dan punya tiga perilaku dasar: `bergerak()`, `bersuara()`, dan `berkembangBiak()`. `Kucing`, `Anjing`, dan `Burung` mewarisi semuanya, lalu mengganti isi ketiga method itu sesuai karakter masing-masing. `Main` membuat tiga hewan, mengubah nama kucing lewat `setNama`, memasukkannya ke array `Hewan[]`, dan memanggil ketiga method tersebut dengan `for-each`.

## 🧩 Komponen Utama yang Diterapkan

### 🧱 Class Induk dengan Field Private

```java
public class Hewan {
    private String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    protected void bergerak() {
        System.out.println(nama + " sedang bergerak.");
    }
}
```

`nama` hanya bisa diubah lewat `setNama`, sedangkan method perilaku dibuat `protected` agar bisa dipakai subclass dan class lain di package yang sama.

### 🌳 Inheritance dan super

```java
public class Kucing extends Hewan {
    public Kucing(String nama) {
        super(nama);
    }
}
```

Constructor anak wajib memanggil constructor induk supaya `nama` terisi.

### ♻️ Override Method

```java
@Override
protected void bersuara() {
    System.out.println(getNama() + " sedang mengeong.");
}
```

`Kucing` mengeong, `Anjing` menggonggong, `Burung` berkicau. `berkembangBiak()` juga di-override: kucing dan anjing melahirkan, burung bertelur.

### 🎭 Polymorphism lewat Array dan for-each

```java
Hewan[] daftarHewan = {kucing, anjing, burung};

for (Hewan hewan : daftarHewan) {
    System.out.println("\n=== " + hewan.getNama() + " ===");
    hewan.bergerak();
    hewan.bersuara();
    hewan.berkembangBiak();
}
```

Variabelnya bertipe `Hewan`, tetapi method yang dijalankan adalah versi milik object aslinya. Inilah polymorphism.

### ✏️ Getter dan Setter

```java
System.out.println("Nama kucing sebelum diubah: " + kucing.getNama());
kucing.setNama("Mimi");
System.out.println("Nama kucing setelah diubah: " + kucing.getNama());
```

Output-nya `Miko` lalu `Mimi`, membuktikan field `private` tetap bisa diubah dengan aman lewat setter.

## 🔑 Konsep Kunci & Catatan

- `extends` membuat class anak mewarisi field dan method induk.
- `super(nama)` harus jadi statement pertama di constructor anak.
- `@Override` membuat compiler memeriksa apakah signature method benar-benar menimpa method induk.
- `protected` bisa diakses dari subclass dan dari class lain di package yang sama.
- Tipe variabel (`Hewan`) menentukan method apa yang boleh dipanggil; object asli menentukan versi method mana yang jalan.
- Di kode ini `Hewan` belum `abstract` dan semua method punya implementasi default, jadi tidak ada method yang wajib di-override.
- Kalau `Main` dipindah ke package lain, pemanggilan method `protected` akan gagal — itu batas dari `protected`.

## 📂 File di Pertemuan Ini

| File | Isi |
| :--- | :--- |
| `pertemuan10/Hewan.java` | Class induk: field `nama`, getter/setter, tiga method perilaku default. |
| `pertemuan10/Kucing.java` | Berjalan, mengeong, melahirkan. |
| `pertemuan10/Anjing.java` | Berlari, menggonggong, melahirkan. |
| `pertemuan10/Burung.java` | Terbang, berkicau, bertelur. |
| `pertemuan10/Main.java` | Demo `setNama`, array `Hewan[]`, dan `for-each`. |
| `output.txt` | Contoh output program. |

## ▶️ Cara Menjalankan

Dari root repo:

```bash
cd "PERT 10"
javac -d . pertemuan10/*.java
java pertemuan10.Main
```

Flag `-d .` diperlukan karena source memakai `package pertemuan10;`, sehingga hasil kompilasi masuk ke folder `pertemuan10/`.

Kalau muncul `UnsupportedClassVersionError`, artinya `java` dan `javac` di PATH berasal dari versi JDK berbeda. Pastikan keduanya dijalankan dari JDK yang sama.

## ✅ Kesimpulan

Pertemuan ini merangkum inheritance dan polymorphism: satu class induk menyimpan data dan perilaku umum, class anak menyesuaikan perilakunya, dan satu array bertipe induk bisa menjalankan perilaku berbeda dari tiap object.
