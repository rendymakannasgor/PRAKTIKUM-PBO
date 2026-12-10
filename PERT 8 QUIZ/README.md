# 📚 Pertemuan 8 — Inheritance dan Polymorphism

Tiga quiz yang membangun hierarki class dengan `extends`, `super`, dan `@Override`. Materi ini menunjukkan bagaimana class anak mewarisi dan mengubah perilaku class induk.

## 🎯 Tujuan Pembelajaran

- Membuat class anak dengan `extends`.
- Memanggil constructor induk lewat `super(...)`.
- Meng-override method dengan `@Override`.
- Membedakan single, hierarchical, dan multilevel inheritance.
- Melihat polymorphism lewat method yang sama dengan perilaku berbeda.

## 📖 Ringkasan Materi

- `Quiz1_Employee.java`: `Employee` menjadi induk `Manager`, `Programmer`, dan `Designer`; `SeniorProgrammer` melanjutkan `Programmer` (multilevel).
- `Quiz2_Fruits.java`: `Fruits` menjadi induk `Apple`, `Banana`, `Orange`; `GreenApple` melanjutkan `Apple`.
- `Quiz3_Person.java`: `Person` menjadi induk `Student` dan `Lecturer`; `GraduateStudent` melanjutkan `Student`.

## 🧩 Komponen Utama yang Diterapkan

### 🌳 Inheritance

```java
class Manager extends Employee {
    Manager(String nama, double gajiPokok, double tunjangan) {
        super(nama, gajiPokok);
        this.tunjangan = tunjangan;
    }
}
```

### ⬆️ Memanggil Induk dengan super

```java
class GreenApple extends Apple {
    GreenApple(String nama, String warna, int berat) {
        super(nama, warna, berat);
    }
}
```

### ♻️ Override Method

```java
@Override
double hitungGaji() {
    return gajiPokok + tunjangan;
}
```

### 🎭 Polymorphism

```java
Employee m = new Manager("A", 5000000, 1000000);
Employee p = new Programmer("B", 4000000, 500000);
// method yang sama, hasil berbeda
```

## 🔑 Konsep Kunci & Catatan

- `extends` membuat class anak mewarisi field dan method yang bisa diakses.
- `super(...)` harus jadi statement pertama di constructor anak.
- `@Override` membantu compiler memastikan signature method benar.
- **Single inheritance**: satu class anak punya satu induk.
- **Hierarchical**: banyak class anak dari satu induk.
- **Multilevel**: class anak menjadi induk untuk class lain.
- Override berbeda dari overload: override mengganti perilaku, overload membedakan parameter.

## 📂 File di Pertemuan Ini

| File | Isi |
| :--- | :--- |
| `Quiz1_Employee.java` | Hierarki `Employee` → `Manager`, `Programmer`, `Designer`, `SeniorProgrammer`. |
| `Quiz2_Fruits.java` | Hierarki `Fruits` → `Apple`, `Banana`, `Orange`, `GreenApple`. |
| `Quiz3_Person.java` | Hierarki `Person` → `Student`, `Lecturer`, `GraduateStudent`. |

## ▶️ Cara Menjalankan

```bash
cd "PERT 8 QUIZ"
javac Quiz1_Employee.java Quiz2_Fruits.java Quiz3_Person.java
java Quiz1_Employee
java Quiz2_Fruits
java Quiz3_Person
```

## ✅ Kesimpulan

Inheritance memungkinkan kode umum ditulis sekali di class induk, lalu dispesialisasi di class anak. Polymorphism membuat satu tipe bisa memiliki banyak bentuk perilaku.
