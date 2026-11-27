import java.util.Scanner;

class Person {
    String nama;
    int umur;

    Person(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    void perkenalan() {
        System.out.println("Nama : " + nama);
        System.out.println("Umur : " + umur + " tahun");
    }
}

class Student extends Person {
    String nim;
    String jurusan;

    Student(String nama, int umur, String nim, String jurusan) {
        super(nama, umur);
        this.nim = nim;
        this.jurusan = jurusan;
    }

    @Override
    void perkenalan() {
        super.perkenalan();
        System.out.println("NIM     : " + nim);
        System.out.println("Jurusan : " + jurusan);
    }

    void belajar() {
        System.out.println(nama + " sedang belajar.");
    }
}

class Lecturer extends Person {
    String nidn;
    String mataKuliah;

    Lecturer(String nama, int umur, String nidn, String mataKuliah) {
        super(nama, umur);
        this.nidn = nidn;
        this.mataKuliah = mataKuliah;
    }

    @Override
    void perkenalan() {
        super.perkenalan();
        System.out.println("NIDN     : " + nidn);
        System.out.println("Mengajar : " + mataKuliah);
    }

    void mengajar() {
        System.out.println(nama + " sedang mengajar " + mataKuliah + ".");
    }
}

// Multilevel: GraduateStudent -> Student -> Person
class GraduateStudent extends Student {
    String judulTesis;

    GraduateStudent(String nama, int umur, String nim, String jurusan, String judulTesis) {
        super(nama, umur, nim, jurusan);
        this.judulTesis = judulTesis;
    }

    @Override
    void perkenalan() {
        super.perkenalan();
        System.out.println("Judul Tesis : " + judulTesis);
    }
}

public class Quiz3_Person {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Data Student ===");
        System.out.print("Nama    : ");
        String nama1 = input.nextLine();
        System.out.print("Umur    : ");
        int umur1 = Integer.parseInt(input.nextLine());
        System.out.print("NIM     : ");
        String nim1 = input.nextLine();
        System.out.print("Jurusan : ");
        String jurusan1 = input.nextLine();
        Student mhs = new Student(nama1, umur1, nim1, jurusan1);

        System.out.println("\n=== Data Lecturer ===");
        System.out.print("Nama       : ");
        String nama2 = input.nextLine();
        System.out.print("Umur       : ");
        int umur2 = Integer.parseInt(input.nextLine());
        System.out.print("NIDN       : ");
        String nidn = input.nextLine();
        System.out.print("Mata kuliah: ");
        String mk = input.nextLine();
        Lecturer dosen = new Lecturer(nama2, umur2, nidn, mk);

        System.out.println("\n=== Data Graduate Student ===");
        System.out.print("Nama        : ");
        String nama3 = input.nextLine();
        System.out.print("Umur        : ");
        int umur3 = Integer.parseInt(input.nextLine());
        System.out.print("NIM         : ");
        String nim3 = input.nextLine();
        System.out.print("Jurusan     : ");
        String jurusan3 = input.nextLine();
        System.out.print("Judul tesis : ");
        String tesis = input.nextLine();
        GraduateStudent s2 = new GraduateStudent(nama3, umur3, nim3, jurusan3, tesis);

        System.out.println("\n===== HASIL =====");
        mhs.perkenalan();
        mhs.belajar();
        System.out.println();

        dosen.perkenalan();
        dosen.mengajar();
        System.out.println();

        s2.perkenalan();
        s2.belajar();

        input.close();
    }
}
