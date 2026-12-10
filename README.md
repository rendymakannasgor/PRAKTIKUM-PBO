# ☕ PRAKTIKUM PBO — Java OOP Lab

Kumpulan tugas praktikum **Pemrograman Berorientasi Objek (PBO)** dari Pertemuan 1 sampai Pertemuan 10. Semua program ditulis dengan **Java** dan dijalankan lewat terminal.

> Setiap folder pertemuan punya README sendiri yang menjelaskan tujuan, materi, komponen kode, dan cara menjalankannya.

## 📚 Daftar Pertemuan

| Pertemuan | Topik | Folder |
| :--- | :--- | :--- |
| 1 | Dasar Java: input, variabel, operator | [PERT 1](./PERT%201/README.md) |
| 2 | Output, array, dan perulangan | [PERT 2](./PERT%202/README.md) |
| 3 | Percabangan dan logika kondisi | [PERT 3 QUIZ](./PERT%203%20QUIZ/README.md) |
| 4–5 | Method, switch, perulangan, class dasar | [PERT 4 DAN 5](./PERT%204%20DAN%205/README.md) |
| 6 | Class, object, encapsulation, constructor | [PERT 6 QUIZ](./PERT%206%20QUIZ/README.md) |
| 7 | Urutan method dan pass-by-value/reference | [PERT 7 QUIZ](./PERT%207%20QUIZ/README.md) |
| 8 | Inheritance dan polymorphism | [PERT 8 QUIZ](./PERT%208%20QUIZ/README.md) |
| 9 | Mini project: sistem penyewaan futsal | [PROJECT PERT 9](./PROJECT%20PERT%209/README.md) |
| 10 | Inheritance dan polymorphism: hewan | [PERT 10](./PERT%2010/README.md) |

## ▶️ Cara Menjalankan

Masuk ke folder pertemuan, kompilasi file `.java`, lalu jalankan class yang punya `main`.

```bash
cd "PERT 2"
javac TesJava.java
java TesJava
```

Untuk folder dengan banyak class yang saling bergantung, cukup kompilasi file yang punya `main` — `javac` akan ikut mengompilasi class lain yang dipakai:

```bash
javac Main.java
java Main
```

Hindari `javac *.java` jika di folder itu masih ada `tempCodeRunnerFile.java`, karena isinya bisa mendeklarasikan class yang sama dan membuat kompilasi bentrok.

## 📝 Catatan

- `tempCodeRunnerFile.java` adalah file sementara dari ekstensi Code Runner, bukan bagian dari tugas.
- Kalau muncul `UnsupportedClassVersionError`, `java` dan `javac` di PATH berasal dari versi JDK berbeda — kompilasi dan jalankan dengan JDK yang sama.
- `PERT 6 QUIZ/QUIZ/Mahasiswa.java` adalah quiz yang belum selesai (kehabisan waktu) dan diunggah apa adanya, jadi belum bisa dijalankan sampai `setNilaiUAS` dan `tampilkanData()` diselesaikan.

---

Dibuat oleh **Rendy Gilang Afkara** · Teknik Informatika, Universitas Esa Unggul.
