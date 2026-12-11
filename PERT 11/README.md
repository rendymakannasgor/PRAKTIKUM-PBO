# Praktikum Pemrograman Berorientasi Objek

Repository ini berisi tugas praktikum mata kuliah Pemrograman Berorientasi Objek (PBO) menggunakan bahasa Java.

**Nama:** Rendy Gilang Afkara
**NIM:** 20250801082
**Kelas:** CR001
**Dosen Pengampu:** Qori Halimatul Hidayah, S.Pd., M.Kom.
**Fakultas:** Ilmu Komputer, Universitas Esa Unggul

---

## Pertemuan 11: Exception Handling

Pada pertemuan ini dipelajari cara menangani kesalahan saat program berjalan (exception) menggunakan `try`, `catch`, `finally`, `throw`, dan `throws`. Ada 5 soal latihan, dan masing-masing dikerjakan dalam satu file Java.

### Isi Folder

- `Soal1.java` : tebak output `try`, `catch`, `finally`
- `Soal2.java` : membuktikan jenis exception dari 4 potongan kode
- `Soal3.java` : kode `Scanner` yang sudah diperbaiki bug-nya
- `Soal4.java` : method `tarikSaldo` dengan `throw` dan `throws`
- `Soal5.java` : pembagian dua bilangan dengan multi-catch, loop, dan `finally`
- `LAPORAN_PERTEMUAN_11_PBO.docx` : laporan lengkap beserta penjelasan

---

### Soal 1: Tebak Output (try, catch, finally)

```java
public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};
        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");
        }
        System.out.println("E");
    }
}
```

**Output:**

```
A
C
D
E
```

Program mengakses `angka[3]` pada array yang hanya punya 3 elemen (indeks 0 sampai 2), sehingga terjadi `ArrayIndexOutOfBoundsException`. Baris `"B"` tidak tercetak karena program langsung pindah ke blok `catch`. Blok `finally` tetap dijalankan, lalu program lanjut mencetak `"E"`.

---

### Soal 2: Identifikasi Jenis Exception

```java
public class Soal2 {
    public static void main(String[] args) {
        try {
            int hasil = 15 / 0;
        } catch (Exception e) {
            System.out.println("1. " + e.getClass().getSimpleName());
        }
        try {
            String nama = null;
            System.out.println(nama.length());
        } catch (Exception e) {
            System.out.println("2. " + e.getClass().getSimpleName());
        }
        try {
            int nilai = Integer.parseInt("sepuluh");
        } catch (Exception e) {
            System.out.println("3. " + e.getClass().getSimpleName());
        }
        try {
            int[] data = {1, 2};
            System.out.println(data[5]);
        } catch (Exception e) {
            System.out.println("4. " + e.getClass().getSimpleName());
        }
    }
}
```

**Output:**

```
1. ArithmeticException
2. NullPointerException
3. NumberFormatException
4. ArrayIndexOutOfBoundsException
```

- `15 / 0` menghasilkan `ArithmeticException`
- `nama.length()` pada `null` menghasilkan `NullPointerException`
- `Integer.parseInt("sepuluh")` menghasilkan `NumberFormatException`
- `data[5]` pada array 2 elemen menghasilkan `ArrayIndexOutOfBoundsException`

---

### Soal 3: Cari dan Perbaiki Bug

Ada dua kesalahan pada kode awal:

1. Urutan `catch` terbalik. `catch (Exception e)` berada di atas `catch (InputMismatchException e)`, padahal `Exception` adalah class induknya. Urutannya harus dari yang paling spesifik.
2. Input yang salah tidak dibuang dari `Scanner`, sehingga perulangan tidak pernah berhenti. Perbaikannya dengan memanggil `sc.next()` di dalam `catch`.

Kode setelah diperbaiki:

```java
import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                System.out.println("Umur: " + umur);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.next();
            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
            }
        }
    }
}
```

**Output** (input `abc`, lalu `25`):

```
Masukkan umur: abc
Harus berupa angka!
Masukkan umur: 25
Umur: 25
```

---

### Soal 4: throw dan throws

```java
public class Soal4 {
    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }
        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

**Output:**

```
Error: Saldo tidak mencukupi
```

Method `tarikSaldo` melempar exception dengan `throw` jika jumlah penarikan tidak lebih dari 0 atau melebihi saldo. Kata `throws` pada deklarasi method memberi tahu bahwa method ini bisa melempar exception, jadi pemanggilnya harus memakai `try-catch`. Pesan error ditampilkan dengan `e.getMessage()`.

---

### Soal 5: Multi-catch, Loop, dan finally

```java
import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();
                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();
                int hasil = a / b;
                System.out.println("Hasil: " + a + " / " + b + " = " + hasil);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa bilangan bulat!");
                sc.nextLine();
            } catch (ArithmeticException e) {
                System.out.println("Pembagi tidak boleh 0!");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }
    }
}
```

**Output** (input `x`, lalu `10` dan `0`, lalu `10` dan `2`):

```
Masukkan bilangan a: x
Input harus berupa bilangan bulat!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 10
Masukkan bilangan b: 0
Pembagi tidak boleh 0!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 10
Masukkan bilangan b: 2
Hasil: 10 / 2 = 5
--- Proses pengecekan selesai ---
```

Program meminta dua bilangan bulat lalu menampilkan hasil bagi. Jika input bukan angka (`InputMismatchException`) atau pembagi bernilai 0 (`ArithmeticException`), program meminta input lagi. Blok `finally` mencetak `--- Proses pengecekan selesai ---` di setiap percobaan.

---

## Cara Menjalankan

Pastikan Java sudah terpasang, lalu jalankan salah satu file lewat terminal:

```
javac Soal1.java
java Soal1
```

Pada Java 11 ke atas, file juga bisa langsung dijalankan tanpa `javac`:

```
java Soal1.java
```

Bisa juga dijalankan lewat NetBeans dengan membuka file lalu menekan Run File.

## Kesimpulan

Dengan exception handling, program tidak langsung berhenti ketika ada kesalahan, dan pesan error bisa dibuat lebih jelas untuk pengguna. Blok `finally` selalu dijalankan, dan urutan `catch` harus dari exception yang spesifik ke yang umum.
