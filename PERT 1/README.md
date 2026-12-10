# 📚 Pertemuan 1 — Dasar Java: Input, Variabel, dan Operator

Pertemuan pertama berisi program Java paling dasar: membaca input, menyimpan nilai di variabel, menghitung luas, lalu menampilkan hasil.

## 🎯 Tujuan Pembelajaran

- Mengenal struktur program Java: `class`, method `main`, dan statement.
- Menerima input dari keyboard menggunakan `Scanner`.
- Menyimpan angka desimal di variabel bertipe `double`.
- Menghitung luas persegi panjang dengan operator aritmatika.
- Menampilkan hasil ke layar dengan `System.out.println`.

## 📖 Ringkasan Materi

Program `java112.java` meminta panjang dan lebar, menghitung `panjang * lebar`, lalu mencetak luasnya. Ini latihan alur program: input → proses → output.

## 🧩 Komponen Utama yang Diterapkan

### 📥 Membaca Input

```java
Scanner input = new Scanner(System.in);
double panjang = input.nextDouble();
```

`Scanner` membungkus `System.in` (keyboard), dan `nextDouble()` membaca angka desimal.

### 🧮 Variabel dan Operator

```java
double luas = panjang * lebar;
```

`double` dipakai karena panjang dan lebar bisa berupa desimal. `*` adalah operator perkalian.

### 🖨️ Menampilkan Output

```java
System.out.println("Hasil luas : " + luas);
```

Tanda `+` menggabungkan teks dengan nilai variabel.

### 🧹 Menutup Scanner

```java
input.close();
```

Sumber daya input ditutup setelah selesai dipakai.

## 🔑 Konsep Kunci & Catatan

- `import java.util.Scanner;` wajib ada sebelum memakai `Scanner`.
- Tipe data harus cocok dengan method input: `nextInt()` untuk `int`, `nextDouble()` untuk `double`.
- Method `main` adalah titik masuk program.
- Java bersifat case-sensitive: `System` dan `system` berbeda.
- File ini memakai `package PERT1;`, jadi class hasil kompilasi berada di folder `PERT1`.

## 📂 File di Pertemuan Ini

| File | Isi |
| :--- | :--- |
| `java112.java` | Program luas persegi panjang dengan input `Scanner`. |

## ▶️ Cara Menjalankan

```bash
cd "PERT 1"
javac -d . java112.java
java PERT1.java112
```

## ✅ Kesimpulan

Pertemuan ini membangun fondasi: cara membuat program Java, membaca input, menyimpan nilai, menghitung dengan operator, dan menampilkan hasil.
